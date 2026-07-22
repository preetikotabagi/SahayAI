package com.sahayai.controller;

import com.sahayai.dto.UserProfileRequest;
import com.sahayai.dto.UserProfileResponse;
import com.sahayai.service.UserProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
@RequiredArgsConstructor
public class UserProfileController {

    private final UserProfileService userProfileService;

    @PostMapping
    public UserProfileResponse createProfile(@Valid @RequestBody UserProfileRequest request) {
        return userProfileService.createProfile(request);
    }

    @GetMapping
    public UserProfileResponse getProfile() {
        return userProfileService.getProfile();
    }

    @PutMapping
    public UserProfileResponse updateProfile(@Valid @RequestBody UserProfileRequest request) {
        return userProfileService.updateProfile(request);
    }
}