package com.example.Ns.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CodeSubmissionDto {

    @NotBlank(message = "Problem ID is required")
    private String problemId;

    @NotBlank(message = "Code is required")
    private String code;
}
