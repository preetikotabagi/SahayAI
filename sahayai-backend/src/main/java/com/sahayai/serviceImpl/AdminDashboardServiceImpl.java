package com.sahayai.serviceImpl;

import com.sahayai.dto.AdminDashboardResponse;
import com.sahayai.repository.ApplicationRepository;
import com.sahayai.repository.SchemeRepository;
import com.sahayai.repository.UserRepository;
import com.sahayai.service.AdminDashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.sahayai.entity.ApplicationStatus;

@Service
@RequiredArgsConstructor
public class AdminDashboardServiceImpl implements AdminDashboardService {

    private final UserRepository userRepository;
    private final SchemeRepository schemeRepository;
    private final ApplicationRepository applicationRepository;

    @Override
    public AdminDashboardResponse getAdminDashboard() {
        

        return new AdminDashboardResponse(
                userRepository.count(),
                schemeRepository.count(),
                applicationRepository.count(),
                applicationRepository.countByStatus(ApplicationStatus.UNDER_REVIEW),
                applicationRepository.countByStatus(ApplicationStatus.APPROVED),
                applicationRepository.countByStatus(ApplicationStatus.REJECTED)
        );
    }
}