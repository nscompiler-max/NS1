package com.example.Ns.controller;

import com.example.Ns.dto.LoginRequest;
import com.example.Ns.dto.LoginResponse;
import com.example.Ns.entity.User;
import com.example.Ns.repository.UserRepository;
import com.example.Ns.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final UserRepository userRepository;

    @Autowired
    public AuthController(AuthenticationManager authenticationManager,
                          JwtTokenProvider tokenProvider,
                          UserRepository userRepository) {
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) {
        try {
            // 1. Authenticate user against Spring Security AuthenticationManager
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getUserId(),
                            loginRequest.getPassword()
                    )
            );

            // 2. Fetch user details from database
            User user = userRepository.findByUserId(loginRequest.getUserId())
                    .orElseThrow(() -> new RuntimeException("User details not found"));

            // 3. Generate JWT Token
            String token = tokenProvider.generateToken(user.getUserId(), user.getRole().name());

            // 4. Build success response (Pass user.getRole() directly as the enum type)
            LoginResponse response = LoginResponse.builder()
                    .success(true)
                    .message("Login successful")
                    .token(token)
                    .userId(user.getUserId())
                    .fullName(user.getFullName())
                    .role(user.getRole()) // <-- Fixed: removed .name() to match Role enum type
                    .build();

            return ResponseEntity.ok(response);

        } catch (BadCredentialsException e) {
            // Return 401 UNAUTHORIZED on invalid credentials
            LoginResponse response = LoginResponse.builder()
                    .success(false)
                    .message("Invalid User ID or Password")
                    .build();

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);

        } catch (Exception e) {
            // Return 500 INTERNAL SERVER ERROR for unexpected errors
            LoginResponse response = LoginResponse.builder()
                    .success(false)
                    .message("An error occurred during authentication: " + e.getMessage())
                    .build();

            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
}