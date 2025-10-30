package ai.shodh.contest.services;


import ai.shodh.contest.dto.SubmissionRequest;
import ai.shodh.contest.entity.*;
import ai.shodh.contest.entity.enums.Verdict;
import ai.shodh.contest.repository.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;


import java.time.Instant;


@Service
@RequiredArgsConstructor
public class JudgeQueueService {
private final SubmissionRepository subRepo;
private final ProblemRepository problemRepo;
private final UserRepository userRepo;
private final JudgeService judgeService;


@Transactional
public Submission enqueue(SubmissionRequest req) {
Problem problem = problemRepo.findById(req.problemId()).orElseThrow();
User user = userRepo.findByHandle(req.handle()).orElseGet(() -> userRepo.save(User.builder().handle(req.handle()).build()));
Submission s = Submission.builder()
.user(user)
.problem(problem)
.language(req.language())
.sourceCode(req.sourceCode())
.verdict(Verdict.PENDING)
.createdAt(Instant.now())
.build();
subRepo.save(s);
processAsync(s.getId());
return s;
}


@Async("judgeExecutor")
public void processAsync(Long submissionId) {
judgeService.judge(submissionId);
}
}
