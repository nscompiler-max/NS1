package com.example.Ns.dto;

import com.example.Ns.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoginResponse {

    private boolean success;
    private String message;
    private String token;
    private Long id;
    private String userId;
    private String fullName;
    private String mobileNumber;
    private String email;
    private Role role;
}