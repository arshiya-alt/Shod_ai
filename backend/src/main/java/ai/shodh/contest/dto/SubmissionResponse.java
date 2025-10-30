package ai.shodh.contest.dto;


import ai.shodh.contest.entity.enums.Verdict;


public record SubmissionResponse(Long submissionId, Verdict verdict, Long elapsedMillis) {}
