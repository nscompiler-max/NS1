package com.example.Ns.service;

import com.example.Ns.dto.AiQueryDto;
import com.example.Ns.dto.AiResponseDto;
import com.example.Ns.entity.Task;
import com.example.Ns.entity.TaskStatus;
import com.example.Ns.entity.UnansweredQuery;
import com.example.Ns.entity.User;
import com.example.Ns.enums.Role;
import com.example.Ns.repository.TaskRepository;
import com.example.Ns.repository.UnansweredQueryRepository;
import com.example.Ns.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AiSupportService {

    private final UnansweredQueryRepository unansweredQueryRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    public AiResponseDto answerQuestion(AiQueryDto dto) {
        String question = dto.getQuestion() == null ? "" : dto.getQuestion().toLowerCase();
        boolean requiresHumanReview = question.contains("debug")
                || question.contains("error")
                || question.contains("exception")
                || question.contains("deployment")
                || question.contains("production")
                || question.contains("spring boot")
                || question.contains("java")
                || question.contains("react")
                || question.contains("docker");

        if (requiresHumanReview) {
            UnansweredQuery unansweredQuery = unansweredQueryRepository.save(UnansweredQuery.builder()
                    .userId(dto.getUserId())
                    .question(dto.getQuestion())
                    .resolved(false)
                    .build());

            List<User> managers = userRepository.findAllByRole(Role.MANAGER);
            if (!managers.isEmpty()) {
                User manager = managers.get(0);
                taskRepository.save(Task.builder()
                        .title("AI Escalation Review")
                        .description("Review unanswered AI support query: " + unansweredQuery.getQuestion())
                        .assignedByUserId(manager.getUserId())
                        .assignedToUserId(manager.getUserId())
                        .status(TaskStatus.PENDING)
                        .build());
            }

            return AiResponseDto.builder()
                    .answer("Your question has been escalated to a human mentor for review.")
                    .queuedForReview(true)
                    .build();
        }

        return AiResponseDto.builder()
                .answer("I can help with guided learning concepts, but I cannot reveal hidden implementation details or internal stacks.")
                .queuedForReview(false)
                .build();
    }

    public List<UnansweredQuery> getPendingQueries() {
        return unansweredQueryRepository.findAllByResolvedFalse();
    }

    public UnansweredQuery replyToQuery(Long queryId, String answer, String managerId) {
        UnansweredQuery query = unansweredQueryRepository.findById(queryId)
                .orElseThrow(() -> new IllegalArgumentException("Unanswered query not found"));

        query.setAnswer(answer);
        query.setResolved(true);
        unansweredQueryRepository.save(query);

        if (managerId != null && !managerId.isBlank()) {
            taskRepository.save(Task.builder()
                    .title("Resolved AI Escalation")
                    .description("Manager " + managerId + " responded to AI escalation: " + query.getQuestion())
                    .assignedByUserId(managerId)
                    .assignedToUserId(managerId)
                    .status(TaskStatus.COMPLETED)
                    .build());
        }

        return query;
    }
}
