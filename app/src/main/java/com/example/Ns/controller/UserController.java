package com.example.Ns.controller;

import com.example.Ns.dto.PasswordUpdateRequestDto;
import com.example.Ns.dto.UserRequestDto;
import com.example.Ns.dto.UserResponseDto;
import com.example.Ns.enums.Role;
import com.example.Ns.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Create a new user (ADMIN only)
    @PostMapping
    public ResponseEntity<UserResponseDto> createUser(@Valid @RequestBody UserRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(dto));
    }

    // Get all users
    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // Get user by User ID
    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDto> getUserByUserId(@PathVariable String userId) {
        return ResponseEntity.ok(userService.getUserByUserId(userId));
    }

    // Get users filtered by Role
    @GetMapping("/role/{role}")
    public ResponseEntity<List<UserResponseDto>> getUsersByRole(@PathVariable Role role) {
        return ResponseEntity.ok(userService.getUsersByRole(role));
    }

    // Get logged-in user profile
    @GetMapping("/me")
    public ResponseEntity<UserResponseDto> getMyProfile(Authentication auth) {
        return ResponseEntity.ok(userService.getUserByUserId(auth.getName()));
    }

    // Update user details
    @PutMapping("/{userId}")
    public ResponseEntity<UserResponseDto> updateUser(
            @PathVariable String userId,
            @Valid @RequestBody UserRequestDto dto) {
        return ResponseEntity.ok(userService.updateUser(userId, dto));
    }

    // Toggle active status (Enable/Disable user)
    @PatchMapping("/{userId}/status")
    public ResponseEntity<UserResponseDto> toggleUserStatus(
            @PathVariable String userId,
            @RequestParam boolean active) {
        return ResponseEntity.ok(userService.toggleUserStatus(userId, active));
    }

    // Update password for logged-in user
    @PostMapping("/change-password")
    public ResponseEntity<Void> updatePassword(
            Authentication auth,
            @Valid @RequestBody PasswordUpdateRequestDto dto) {
        userService.updatePassword(auth.getName(), dto);
        return ResponseEntity.ok().build();
    }

    // Delete user
    @DeleteMapping("/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable String userId) {
        userService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
}