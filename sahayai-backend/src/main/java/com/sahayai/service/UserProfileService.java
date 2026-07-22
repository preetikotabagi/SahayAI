package com.sahayai.service;

import com.sahayai.dto.UserProfileRequest;
import com.sahayai.dto.UserProfileResponse;

public interface UserProfileService {

    UserProfileResponse createProfile(UserProfileRequest request);

    UserProfileResponse getProfile();

    UserProfileResponse updateProfile(UserProfileRequest request);
}