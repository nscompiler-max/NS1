package com.example.Ns.controller;

import com.example.Ns.dto.UserResponseDto;
import com.example.Ns.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class LegacySupportController {

    private final UserService userService;

    @GetMapping("/api/users/profile")
    public ResponseEntity<UserResponseDto> getCurrentUserProfile(Authentication authentication) {
        if (authentication == null || authentication.getName() == null) {
            return ResponseEntity.status(401).build();
        }
        return ResponseEntity.ok(userService.getUserByUserId(authentication.getName()));
    }
}
