package ai.shodh.contest.services;


import ai.shodh.contest.entity.*;
import ai.shodh.contest.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;


@Service
@RequiredArgsConstructor
public class ContestService {
private final ContestRepository contestRepo;
private final ProblemRepository problemRepo;


public Contest getContest(Long id) {
return contestRepo.findById(id).orElseThrow();
}


public List<Problem> getProblems(Long contestId) {
return problemRepo.findByContest_Id(contestId);
}
}
