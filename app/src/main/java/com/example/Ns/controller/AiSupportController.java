package com.example.Ns.controller;

import com.example.Ns.dto.AiQueryDto;
import com.example.Ns.dto.AiReplyDto;
import com.example.Ns.dto.AiResponseDto;
import com.example.Ns.entity.UnansweredQuery;
import com.example.Ns.service.AiSupportService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AiSupportController {

    private final AiSupportService aiSupportService;

    @PostMapping("/doubt")
    public ResponseEntity<AiResponseDto> answerDoubt(@Valid @RequestBody AiQueryDto request) {
        return ResponseEntity.ok(aiSupportService.answerQuestion(request));
    }

    @GetMapping("/queries")
    public ResponseEntity<List<UnansweredQuery>> getPendingQueries() {
        return ResponseEntity.ok(aiSupportService.getPendingQueries());
    }

    @PostMapping("/queries/{queryId}/reply")
    public ResponseEntity<UnansweredQuery> replyToQuery(
            Authentication authentication,
            @PathVariable Long queryId,
            @Valid @RequestBody AiReplyDto replyDto) {
        String managerId = authentication != null ? authentication.getName() : "MANAGER";
        return ResponseEntity.ok(aiSupportService.replyToQuery(queryId, replyDto.getAnswer(), managerId));
    }
}
