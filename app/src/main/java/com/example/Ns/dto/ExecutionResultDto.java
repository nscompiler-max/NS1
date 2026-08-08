package com.example.Ns.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExecutionResultDto {
    private boolean passed;
    private String message;
    private double memoryUsedMb;
    private long executionTimeMs;
}
