package ai.shodh.contest.services;


import ai.shodh.contest.dto.LeaderboardEntryDto;
import ai.shodh.contest.entity.Submission;
import ai.shodh.contest.entity.enums.Verdict;
import ai.shodh.contest.repository.SubmissionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


import java.util.*;
import java.util.stream.Collectors;


@Service
@RequiredArgsConstructor
public class LeaderboardService {
private final SubmissionRepository subRepo;


public List<LeaderboardEntryDto> leaderboard(Long contestId) {
List<Submission> subs = subRepo.findByProblem_Contest_Id(contestId);
Map<String, List<Submission>> byUser = subs.stream()
.collect(Collectors.groupingBy(s -> s.getUser().getHandle()));


List<LeaderboardEntryDto> rows = new ArrayList<>();
for (var e : byUser.entrySet()) {
String handle = e.getKey();
List<Submission> userSubs = e.getValue();
int solved = (int) userSubs.stream()
.filter(s -> s.getVerdict() == Verdict.ACCEPTED)
.map(s -> s.getProblem().getId())
.collect(Collectors.toSet()).size();
long penalty = userSubs.stream()
.filter(s -> s.getVerdict() == Verdict.ACCEPTED)
.mapToLong(s -> Optional.ofNullable(s.getElapsedMillis()).orElse(0L))
.sum();
rows.add(new LeaderboardEntryDto(handle, solved, penalty));
}
rows.sort(Comparator.comparingInt(LeaderboardEntryDto::solved).reversed()
.thenComparingLong(LeaderboardEntryDto::penaltyMillis));
return rows;
}
}
