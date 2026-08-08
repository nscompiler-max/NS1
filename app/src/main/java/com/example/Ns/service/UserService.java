package com.example.Ns.service;

import com.example.Ns.dto.*;
import com.example.Ns.enums.Role;

import java.util.List;

public interface UserService {

    LoginResponse login(LoginRequest request);

    UserResponseDto createUser(UserRequestDto dto);

    List<UserResponseDto> getAllUsers();

    UserResponseDto getUserByUserId(String userId);

    List<UserResponseDto> getUsersByRole(Role role);

    UserResponseDto updateUser(String userId, UserRequestDto dto);

    UserResponseDto toggleUserStatus(String userId, boolean active);

    void updatePassword(String userId, PasswordUpdateRequestDto dto);

    void deleteUser(String userId);
}