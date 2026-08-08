package com.example.Ns.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateTaskRequest {

    @NotBlank(message = "Title is required")
    private String title;

    private String description;

    @NotBlank(message = "Assigned By User ID is required")
    private String assignedByUserId;

    @NotBlank(message = "Assigned To User ID is required")
    private String assignedToUserId;

    @NotNull(message = "Deadline is required")
    private LocalDateTime deadline;
}