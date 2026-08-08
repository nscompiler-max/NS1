package com.example.Ns.controller;

import com.example.Ns.dto.CreateTaskRequest;
import com.example.Ns.dto.TaskResponse;
import com.example.Ns.dto.UpdateTaskStatusRequest;
import com.example.Ns.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponse> createTask(@Valid @RequestBody CreateTaskRequest request) {
        return new ResponseEntity<>(taskService.createTask(request), HttpStatus.CREATED);
    }

    @PatchMapping("/{taskId}/status")
    public ResponseEntity<TaskResponse> updateTaskStatus(
            @PathVariable Long taskId,
            @Valid @RequestBody UpdateTaskStatusRequest request) {
        return ResponseEntity.ok(taskService.updateTaskStatus(taskId, request));
    }

    @GetMapping("/employee/{userId}")
    public ResponseEntity<List<TaskResponse>> getEmployeeTasks(@PathVariable String userId) {
        return ResponseEntity.ok(taskService.getTasksForEmployee(userId));
    }

    @GetMapping("/manager/{userId}")
    public ResponseEntity<List<TaskResponse>> getManagerTasks(@PathVariable String userId) {
        return ResponseEntity.ok(taskService.getTasksCreatedByManager(userId));
    }
}