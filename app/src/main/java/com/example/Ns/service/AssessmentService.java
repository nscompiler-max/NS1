package com.example.Ns.service;

import com.example.Ns.dto.AssessmentSubmitDto;
import com.example.Ns.entity.Assessment;
import com.example.Ns.entity.AssessmentLog;
import com.example.Ns.repository.AssessmentLogRepository;
import com.example.Ns.repository.AssessmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AssessmentService {

    private final AssessmentRepository assessmentRepository;
    private final AssessmentLogRepository assessmentLogRepository;

    public String submitAssessment(AssessmentSubmitDto dto, String userId) {
        Assessment assessment = assessmentRepository.findById(Long.valueOf(dto.getAssessmentId()))
                .orElseThrow(() -> new IllegalArgumentException("Assessment not found"));

        assessmentLogRepository.save(AssessmentLog.builder()
                .userId(userId)
                .assessmentId(assessment.getId())
                .eventType("SUBMITTED")
                .details("Submitted answers for assessment " + assessment.getTitle())
                .build());

        return "Assessment submitted successfully";
    }
}
