package com.sahayai.service;

import com.sahayai.entity.Application;
import com.sahayai.dto.ApplicationResponse;
import com.sahayai.entity.ApplicationStatus;

import java.util.List;

public interface ApplicationService {

    void applyForScheme(Long schemeId, String email);

    List<ApplicationResponse> getMyApplications(String email);

    void updateApplicationStatus(Long applicationId, ApplicationStatus status);

}