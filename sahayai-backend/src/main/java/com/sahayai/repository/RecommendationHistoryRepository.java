package com.sahayai.repository;

import java.util.List;
import com.sahayai.entity.Scheme;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import com.sahayai.entity.RecommendationHistory;
import com.sahayai.entity.User;

public interface RecommendationHistoryRepository extends JpaRepository<RecommendationHistory, Long> {

    List<RecommendationHistory> findByUser(User user);

    Optional<RecommendationHistory> findByUserAndScheme(User user, Scheme scheme);
}