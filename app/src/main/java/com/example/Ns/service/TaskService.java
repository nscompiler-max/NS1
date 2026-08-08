package com.example.Ns.service;

import com.example.Ns.dto.CreateTaskRequest;
import com.example.Ns.dto.TaskResponse;
import com.example.Ns.dto.UpdateTaskStatusRequest;
import com.example.Ns.entity.Task;
import com.example.Ns.entity.User;
import com.example.Ns.enums.Role;
import com.example.Ns.repository.TaskRepository;
import com.example.Ns.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public TaskResponse createTask(CreateTaskRequest request) {
        User manager = userRepository.findByUserId(request.getAssignedByUserId())
                .orElseThrow(() -> new RuntimeException("Manager not found with ID: " + request.getAssignedByUserId()));

        if (manager.getRole() != Role.MANAGER && manager.getRole() != Role.ADMIN) {
            throw new RuntimeException("Only Managers or Admins can assign tasks");
        }

        User employee = userRepository.findByUserId(request.getAssignedToUserId())
                .orElseThrow(() -> new RuntimeException("Employee not found with ID: " + request.getAssignedToUserId()));

        if (employee.getRole() != Role.EMPLOYEE) {
            throw new RuntimeException("Tasks can only be assigned to Employees");
        }

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .assignedByUserId(request.getAssignedByUserId())
                .assignedToUserId(request.getAssignedToUserId())
                .deadline(request.getDeadline())
                .build();

        Task savedTask = taskRepository.save(task);
        return mapToResponse(savedTask);
    }

    public TaskResponse updateTaskStatus(Long taskId, UpdateTaskStatusRequest request) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found with ID: " + taskId));

        task.setStatus(request.getStatus());
        Task updatedTask = taskRepository.save(task);
        return mapToResponse(updatedTask);
    }

    public List<TaskResponse> getTasksForEmployee(String employeeUserId) {
        return taskRepository.findByAssignedToUserId(employeeUserId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public List<TaskResponse> getTasksCreatedByManager(String managerUserId) {
        return taskRepository.findByAssignedByUserId(managerUserId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private TaskResponse mapToResponse(Task task) {
        return TaskResponse.builder()
                .taskId(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .assignedByUserId(task.getAssignedByUserId())
                .assignedToUserId(task.getAssignedToUserId())
                .status(task.getStatus())
                .deadline(task.getDeadline())
                .createdAt(task.getCreatedAt())
                .updatedAt(task.getUpdatedAt())
                .build();
    }
}