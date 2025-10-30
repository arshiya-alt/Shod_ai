package ai.shodh.contest.dto;


import ai.shodh.contest.entity.enums.Language;
import jakarta.validation.constraints.*;


public record SubmissionRequest(
@NotNull Long contestId,
@NotNull Long problemId,
@NotBlank String handle,
@NotNull Language language,
@NotBlank String sourceCode
) {}