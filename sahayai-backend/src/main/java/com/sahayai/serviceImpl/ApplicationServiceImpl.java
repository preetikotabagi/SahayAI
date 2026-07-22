package com.sahayai.serviceImpl;

import com.sahayai.entity.Application;
import com.sahayai.entity.Scheme;
import com.sahayai.entity.User;
import com.sahayai.repository.ApplicationRepository;
import com.sahayai.repository.SchemeRepository;
import com.sahayai.repository.UserRepository;
import com.sahayai.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.sahayai.dto.ApplicationResponse;
import com.sahayai.exception.ResourceNotFoundException;
import com.sahayai.entity.ApplicationStatus;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final SchemeRepository schemeRepository;

    @Override
    public void applyForScheme(Long schemeId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Scheme scheme = schemeRepository.findById(schemeId)
                .orElseThrow(() -> new ResourceNotFoundException("Scheme not found"));

        if (applicationRepository.findByUserAndScheme(user, scheme).isPresent()) {
            throw new RuntimeException("You have already applied for this scheme.");
        }

        Application application = Application.builder()
                .user(user)
                .scheme(scheme)
                .appliedDate(LocalDate.now())
                .status(ApplicationStatus.UNDER_REVIEW)
                .build();

        applicationRepository.save(application);
    }

    @Override
    public List<ApplicationResponse> getMyApplications(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return applicationRepository.findByUser(user)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public void updateApplicationStatus(Long applicationId, ApplicationStatus status) {

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));

        application.setStatus(status);

        applicationRepository.save(application);
    }

    private ApplicationResponse mapToResponse(Application application) {

        return new ApplicationResponse(
                application.getId(),
                application.getScheme().getSchemeName(),
                application.getAppliedDate(),
                application.getStatus()
        );
    }
}