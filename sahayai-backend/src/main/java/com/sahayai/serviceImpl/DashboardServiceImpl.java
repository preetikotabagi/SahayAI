package com.sahayai.serviceImpl;

import com.sahayai.dto.DashboardResponse;
import com.sahayai.repository.ApplicationRepository;
import com.sahayai.repository.SchemeRepository;
import com.sahayai.repository.UserRepository;
import com.sahayai.service.DashboardService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.sahayai.repository.FavoriteRepository;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final UserRepository userRepository;
    private final SchemeRepository schemeRepository;
    private final ApplicationRepository applicationRepository;
    private final FavoriteRepository favoriteRepository;

    @Override
    public DashboardResponse getDashboardData() {

        return new DashboardResponse(
                userRepository.count(),
                schemeRepository.count(),
                applicationRepository.count(),
                favoriteRepository.count()
        );
    }
}
