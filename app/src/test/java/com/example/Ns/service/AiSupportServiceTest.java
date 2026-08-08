package com.example.Ns.service;

import com.example.Ns.dto.AiQueryDto;
import com.example.Ns.entity.Task;
import com.example.Ns.entity.UnansweredQuery;
import com.example.Ns.entity.User;
import com.example.Ns.enums.Role;
import com.example.Ns.entity.TaskStatus;
import com.example.Ns.repository.TaskRepository;
import com.example.Ns.repository.UnansweredQueryRepository;
import com.example.Ns.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AiSupportServiceTest {

    @Mock
    private UnansweredQueryRepository unansweredQueryRepository;

    @Mock
    private TaskRepository taskRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AiSupportService aiSupportService;

    @Test
    void shouldEscalateUnhandledQuestionToManagerTask() {
        AiQueryDto dto = AiQueryDto.builder()
                .userId("NS-2601")
                .question("How do I fix a null pointer exception in my code?")
                .build();

        User manager = User.builder()
                .userId("NS-2604")
                .role(Role.MANAGER)
                .build();

        when(userRepository.findAllByRole(Role.MANAGER)).thenReturn(List.of(manager));

        aiSupportService.answerQuestion(dto);

        ArgumentCaptor<UnansweredQuery> unansweredCaptor = ArgumentCaptor.forClass(UnansweredQuery.class);
        verify(unansweredQueryRepository).save(unansweredCaptor.capture());
        assertThat(unansweredCaptor.getValue().getQuestion()).contains("null pointer exception");

        ArgumentCaptor<Task> taskCaptor = ArgumentCaptor.forClass(Task.class);
        verify(taskRepository).save(taskCaptor.capture());
        assertThat(taskCaptor.getValue().getStatus()).isEqualTo(TaskStatus.PENDING);
        assertThat(taskCaptor.getValue().getAssignedToUserId()).isEqualTo("NS-2604");
    }
}
