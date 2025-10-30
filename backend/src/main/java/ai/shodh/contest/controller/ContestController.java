package ai.shodh.contest.controller;


import ai.shodh.contest.dto.LeaderboardEntryDto;
import ai.shodh.contest.entity.Contest;
import ai.shodh.contest.entity.Problem;
import ai.shodh.contest.services.*;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.*;


@RestController
@RequestMapping("/api/contests")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ContestController {
private final ContestService contestService;
private final LeaderboardService leaderboardService;


@GetMapping("/{contestId}")
public Map<String, Object> getContest(@PathVariable Long contestId) {
Contest c = contestService.getContest(contestId);
List<Problem> problems = contestService.getProblems(contestId);
return Map.of(
"id", c.getId(),
"title", c.getTitle(),
"startsAt", c.getStartsAt(),
"endsAt", c.getEndsAt(),
"problems", problems.stream().map(p -> Map.of(
"id", p.getId(),
"title", p.getTitle(),
"statement", p.getStatement()
))
);
}


@GetMapping("/{contestId}/leaderboard")
public List<LeaderboardEntryDto> leaderboard(@PathVariable Long contestId) {
return leaderboardService.leaderboard(contestId);
}
}
