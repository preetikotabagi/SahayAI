package com.sahayai.service;

import com.sahayai.dto.RecommendationHistoryResponse;
import com.sahayai.dto.RecommendationResponse;
import com.sahayai.dto.RecommendationRequest;

import java.util.List;

public interface RecommendationService {

    List<RecommendationHistoryResponse> getRecommendationHistory(String email);

    List<RecommendationResponse> getRecommendations(String email);

    List<RecommendationResponse> filterSchemes(RecommendationRequest request);
}