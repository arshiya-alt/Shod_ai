package ai.shodh.contest.controller;


import ai.shodh.contest.dto.*;
import ai.shodh.contest.entity.Submission;
import ai.shodh.contest.repository.SubmissionRepository;

import ai.shodh.contest.services.JudgeQueueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class SubmissionController {
private final JudgeQueueService queue;
private final SubmissionRepository repo;


@PostMapping
public SubmissionResponse submit(@Valid @RequestBody SubmissionRequest req) {
Submission s = queue.enqueue(req);
return new SubmissionResponse(s.getId(), s.getVerdict(), s.getElapsedMillis());
}


@GetMapping("/{id}")
public SubmissionResponse get(@PathVariable Long id) {
Submission s = repo.findById(id).orElseThrow();
return new SubmissionResponse(s.getId(), s.getVerdict(), s.getElapsedMillis());
}
}