package com.sahayai.service;

import com.sahayai.dto.EligibilityResponse;
import com.sahayai.entity.Scheme;

import java.util.List;

public interface EligibilityService {

    EligibilityResponse checkEligibility(Long schemeId, String email);

    List<Scheme> getEligibleSchemes(String email);

    int calculateScore(String email, Scheme scheme);
    
}