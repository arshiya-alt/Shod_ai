package ai.shodh.contest.services;



import ai.shodh.contest.config.DockerConfig;
import ai.shodh.contest.entity.*;
import ai.shodh.contest.entity.enums.Verdict;
import ai.shodh.contest.repository.*;
import ai.shodh.contest.util.FileUtil;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.io.*;
import java.nio.file.*;
import java.time.Duration;
import java.time.Instant;
import java.util.List;


@Service
@RequiredArgsConstructor
public class JudgeService {
private final SubmissionRepository subRepo;
private final DockerConfig docker;


@Transactional
public void judge(Long submissionId) {
Submission sub = subRepo.findById(submissionId).orElseThrow();
sub.setVerdict(Verdict.RUNNING);
subRepo.save(sub);


List<TestCase> tests = sub.getProblem().getTestCases();
Path tempDir = null;
Instant startAll = Instant.now();
try {
tempDir = Files.createTempDirectory("judge-" + submissionId + "-");
Path src = tempDir.resolve("Main.java");
Files.writeString(src, sub.getSourceCode());


// Prepare input file (concatenate test cases, runner will split per line)
Path input = tempDir.resolve("input.txt");
StringBuilder sb = new StringBuilder();
for (TestCase t : tests) sb.append(t.getInputData()).append("\n===CASE===\n");
Files.writeString(input, sb.toString());


// Prepare expected file
Path expected = tempDir.resolve("expected.txt");
sb.setLength(0);
for (TestCase t : tests) sb.append(t.getExpectedOutput().trim()).append("\n===CASE===\n");
Files.writeString(expected, sb.toString());

// Build docker command
String work = tempDir.toAbsolutePath().toString();
ProcessBuilder pb = new ProcessBuilder(
"docker", "run", "--rm",
"--network", "none",
"--cpus", "1",
"--memory", docker.memoryLimit,
"-v", work + ":/work:ro",
"-v", work + ":/out",
docker.runnerImage,
"/bin/bash", "-lc",
"/runner/run.sh /out/Main.java /work/input.txt /out/actual.txt " + docker.timeLimitSeconds
);
pb.redirectErrorStream(true);
Process p = pb.start();
String logs = new String(p.getInputStream().readAllBytes());
int exit = p.waitFor();


if (exit != 0) {
sub.setVerdict(parseNonZero(logs));
sub.setElapsedMillis(Duration.between(startAll, Instant.now()).toMillis());
subRepo.save(sub);
return;
}


// Compare outputs per case
String actual = Files.readString(tempDir.resolve("actual.txt"));
String expectedStr = Files.readString(expected);
boolean ok = FileUtil.compareCaseWise(actual, expectedStr);
sub.setVerdict(ok ? Verdict.ACCEPTED : Verdict.WRONG_ANSWER);
sub.setElapsedMillis(Duration.between(startAll, Instant.now()).toMillis());
subRepo.save(sub);
} catch (Exception e) {
sub.setVerdict(Verdict.SYSTEM_ERROR);
sub.setElapsedMillis(Duration.between(startAll, Instant.now()).toMillis());
subRepo.save(sub);
} finally {
if (tempDir != null) FileUtil.deleteRecursive(tempDir);
}
}


private Verdict parseNonZero(String logs) {
if (logs.contains("COMPILATION_ERROR")) return Verdict.COMPILATION_ERROR;
if (logs.contains("TIME_LIMIT_EXCEEDED")) return Verdict.TIME_LIMIT_EXCEEDED;
if (logs.contains("RUNTIME_ERROR")) return Verdict.RUNTIME_ERROR;
return Verdict.SYSTEM_ERROR;
}
}
