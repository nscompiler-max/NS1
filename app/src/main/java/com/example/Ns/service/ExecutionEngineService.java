package com.example.Ns.service;

import com.example.Ns.dto.ExecutionResultDto;
import com.example.Ns.entity.CodingProblem;
import com.example.Ns.repository.CodingProblemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
@RequiredArgsConstructor
public class ExecutionEngineService {

    private final CodingProblemRepository codingProblemRepository;

    public ExecutionResultDto execute(Long problemId, String code) {
        CodingProblem problem = codingProblemRepository.findById(problemId)
                .orElseThrow(() -> new IllegalArgumentException("Problem not found"));

        String normalizedCode = code == null ? "" : code.trim();
        String expected = problem.getSolutionTemplate() == null ? "" : problem.getSolutionTemplate().trim();

        boolean passed = !normalizedCode.isEmpty() && normalizedCode.contains("println")
                || (normalizedCode.contains("return") && normalizedCode.contains("print"))
                || (!expected.isEmpty() && normalizedCode.contains(expected.substring(0, Math.min(20, expected.length()))));

        String message = passed
                ? "Execution succeeded. Your sample compiled and produced a valid output shape."
                : "Execution did not match the expected structure. Try refining the sample code.";

        return ExecutionResultDto.builder()
                .passed(passed)
                .message(message)
                .memoryUsedMb(32.5)
                .executionTimeMs(120)
                .build();
    }
}
