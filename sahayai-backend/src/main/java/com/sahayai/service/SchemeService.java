package com.sahayai.service;

import com.sahayai.entity.Scheme;

import java.util.List;

import com.sahayai.dto.RecommendationResponse;

public interface SchemeService {

    Scheme createScheme(Scheme scheme);

    List<Scheme> getAllSchemes();

    Scheme getSchemeById(Long id);

    Scheme updateScheme(Long id, Scheme scheme);

    void deleteScheme(Long id);

    List<Scheme> getRecommendedSchemes(String email);

    List<RecommendationResponse> getRecommendationWithReasons(String email);

    List<Scheme> searchSchemes(String schemeName);

    List<Scheme> getSchemesByState(String state);

}