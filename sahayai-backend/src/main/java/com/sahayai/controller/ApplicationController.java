package com.sahayai.controller;

import com.sahayai.entity.Application;
import com.sahayai.security.JwtService;
import com.sahayai.service.ApplicationService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.sahayai.dto.ApplicationResponse;
import com.sahayai.entity.ApplicationStatus;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;
    private final JwtService jwtService;

    @PostMapping("/{schemeId}")
    public String applyForScheme(@PathVariable Long schemeId,
                                 HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");
        String token = authHeader.substring(7);
        String email = jwtService.extractUsername(token);

        applicationService.applyForScheme(schemeId, email);

        return "Application submitted successfully.";
    }

    @GetMapping
    public List<ApplicationResponse> getMyApplications(HttpServletRequest request) {

        String authHeader = request.getHeader("Authorization");
        String token = authHeader.substring(7);
        String email = jwtService.extractUsername(token);

        return applicationService.getMyApplications(email);
    }

    @PutMapping("/{applicationId}/status")
    public String updateStatus(@PathVariable Long applicationId,
                           @RequestParam ApplicationStatus status) {

        applicationService.updateApplicationStatus(applicationId, status);

        return "Application status updated successfully.";
    }
}