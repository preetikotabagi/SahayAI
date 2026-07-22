package com.sahayai.controller;

import com.sahayai.dto.EligibilityResponse;
import com.sahayai.service.EligibilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import com.sahayai.entity.Scheme;
import java.util.List;

@RestController
@RequestMapping("/api/eligibility")
@RequiredArgsConstructor
public class EligibilityController {

    private final EligibilityService eligibilityService;

    @GetMapping("/check/{schemeId}")
    public EligibilityResponse checkEligibility(
            @PathVariable Long schemeId,
            Authentication authentication) {

        String email = authentication.getName();

        return eligibilityService.checkEligibility(schemeId, email);
    }

    @GetMapping("/schemes")
    public List<Scheme> getEligibleSchemes(Authentication authentication) {

        String email = authentication.getName();

        return eligibilityService.getEligibleSchemes(email);
    }
}