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
public class AiQueryDto {

    @NotBlank(message = "User ID is required")
    private String userId;

    @NotBlank(message = "Question is required")
    private String question;
}
