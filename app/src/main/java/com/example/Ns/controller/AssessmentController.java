package com.example.Ns.controller;

import com.example.Ns.dto.AssessmentSubmitDto;
import com.example.Ns.entity.Assessment;
import com.example.Ns.repository.AssessmentRepository;
import com.example.Ns.service.AssessmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assessments")
@RequiredArgsConstructor
public class AssessmentController {

    private final AssessmentRepository assessmentRepository;
    private final AssessmentService assessmentService;

    @GetMapping
    public ResponseEntity<List<Assessment>> getAllAssessments() {
        return ResponseEntity.ok(assessmentRepository.findAll());
    }

    @PostMapping
    public ResponseEntity<Assessment> createAssessment(@Valid @RequestBody Assessment assessment) {
        return new ResponseEntity<>(assessmentRepository.save(assessment), HttpStatus.CREATED);
    }

    @PostMapping("/{assessmentId}/submit")
    public ResponseEntity<String> submitAssessment(@PathVariable String assessmentId, @Valid @RequestBody AssessmentSubmitDto request) {
        return ResponseEntity.ok(assessmentService.submitAssessment(request, "NS-2601"));
    }
}
