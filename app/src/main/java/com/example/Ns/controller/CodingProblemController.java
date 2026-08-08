package com.example.Ns.controller;

import com.example.Ns.dto.CodeSubmissionDto;
import com.example.Ns.dto.ExecutionResultDto;
import com.example.Ns.entity.CodingProblem;
import com.example.Ns.repository.CodingProblemRepository;
import com.example.Ns.service.ExecutionEngineService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/problems")
@RequiredArgsConstructor
public class CodingProblemController {

    private final CodingProblemRepository codingProblemRepository;
    private final ExecutionEngineService executionEngineService;

    @GetMapping
    public ResponseEntity<List<CodingProblem>> getAllProblems() {
        return ResponseEntity.ok(codingProblemRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<CodingProblem> createProblem(@Valid @RequestBody CodingProblem problem) {
        return new ResponseEntity<>(codingProblemRepository.save(problem), HttpStatus.CREATED);
    }

    @PostMapping("/{problemId}/execute")
    public ResponseEntity<ExecutionResultDto> execute(@PathVariable Long problemId, @Valid @RequestBody CodeSubmissionDto submission) {
        return ResponseEntity.ok(executionEngineService.execute(problemId, submission.getCode()));
    }
}
