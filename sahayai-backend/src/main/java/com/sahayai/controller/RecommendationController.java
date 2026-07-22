package com.sahayai.controller;

import com.sahayai.dto.RecommendationHistoryResponse;
import com.sahayai.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.sahayai.dto.RecommendationResponse;
import com.sahayai.dto.RecommendationRequest;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
@RequiredArgsConstructor
public class RecommendationController {

    private final RecommendationService recommendationService;

    @GetMapping("/history")
    public List<RecommendationHistoryResponse> getHistory(Authentication authentication) {

        return recommendationService.getRecommendationHistory(authentication.getName());
    }

    @GetMapping
    public List<RecommendationResponse> getRecommendations(Authentication authentication) {

        return recommendationService.getRecommendations(authentication.getName());
    }

    @PostMapping("/filter")
    public List<RecommendationResponse> filterSchemes(
            @RequestBody RecommendationRequest request) {

        return recommendationService.filterSchemes(request);
    }
}