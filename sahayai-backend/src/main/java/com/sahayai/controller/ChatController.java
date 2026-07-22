package com.sahayai.controller;

import com.sahayai.dto.ChatRequest;
import com.sahayai.dto.ChatResponse;
import com.sahayai.service.ChatService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public ChatResponse chat(
            @Valid @RequestBody ChatRequest request,
            Authentication authentication) {

        return chatService.askQuestion(
                request.getQuestion(),
                authentication.getName()
        );
    }
}