package com.sahayai.service;

import com.sahayai.dto.ChatResponse;

public interface ChatService {

    ChatResponse askQuestion(String question, String email);
}