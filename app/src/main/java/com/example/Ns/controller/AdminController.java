package com.example.Ns.controller;

import com.example.Ns.dto.AdminDashboardStatsDto;
import com.example.Ns.dto.UserResponseDto;
import com.example.Ns.enums.Role;
import com.example.Ns.service.CourseService;
import com.example.Ns.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AdminController {

    private final UserService userService;
    private final CourseService courseService;

    @GetMapping("/dashboard-stats")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<AdminDashboardStatsDto> getDashboardStats() {
        List<UserResponseDto> users = userService.getAllUsers();

        long totalManagers = users.stream().filter(user -> user.getRole() == Role.MANAGER).count();
        long totalEmployees = users.stream().filter(user -> user.getRole() == Role.EMPLOYEE || user.getRole() == Role.CORE_EMPLOYEE).count();
        long totalStudents = users.stream().filter(user -> user.getRole() == Role.STUDENT).count();
        long totalCourses = courseService.getAllCourses().size();

        AdminDashboardStatsDto stats = AdminDashboardStatsDto.builder()
                .totalManagers(totalManagers)
                .totalEmployees(totalEmployees)
                .totalStudents(totalStudents)
                .totalCourses(totalCourses)
                .build();

        return ResponseEntity.ok(stats);
    }

    @GetMapping("/users")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserResponseDto>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
}
