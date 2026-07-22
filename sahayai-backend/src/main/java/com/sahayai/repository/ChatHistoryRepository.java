package com.sahayai.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sahayai.entity.ChatHistory;
import com.sahayai.entity.User;

public interface ChatHistoryRepository extends JpaRepository<ChatHistory, Long> {

    List<ChatHistory> findByUser(User user);
}