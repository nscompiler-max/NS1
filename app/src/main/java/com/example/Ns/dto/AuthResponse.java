package com.example.Ns.dto;

import com.example.Ns.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String type; // "Bearer"
    private String userId;
    private Role role;
}