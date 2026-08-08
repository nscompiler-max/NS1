package com.example.Ns.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssessmentSubmitDto {

    @NotBlank(message = "Assessment ID is required")
    private String assessmentId;

    private Map<String, String> answers;
}
