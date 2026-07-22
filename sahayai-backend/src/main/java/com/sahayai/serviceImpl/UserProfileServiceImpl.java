package com.sahayai.serviceImpl;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.sahayai.dto.UserProfileRequest;
import com.sahayai.entity.User;
import com.sahayai.entity.UserProfile;
import com.sahayai.repository.UserProfileRepository;
import com.sahayai.repository.UserRepository;
import com.sahayai.service.UserProfileService;
import com.sahayai.dto.UserProfileResponse;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {

    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;

    @Override
    public UserProfileResponse createProfile(UserProfileRequest request) {

        User user = getCurrentUser();

        if (userProfileRepository.findByUser(user).isPresent()) {
            throw new RuntimeException("Profile already exists");
        }

        UserProfile profile = new UserProfile();

        profile.setUser(user);
        profile.setAge(request.getAge());
        profile.setGender(request.getGender());
        profile.setOccupation(request.getOccupation());
        profile.setAnnualIncome(request.getAnnualIncome());
        profile.setCategory(request.getCategory());
        profile.setEducationLevel(request.getEducationLevel());
        profile.setStudent(request.getStudent());
        profile.setFarmer(request.getFarmer());
        profile.setDisability(request.getDisability());
        profile.setMaritalStatus(request.getMaritalStatus());
        profile.setEmploymentStatus(request.getEmploymentStatus());
        profile.setFamilySize(request.getFamilySize());
        profile.setMinorityStatus(request.getMinorityStatus());
        profile.setExServiceman(request.getExServiceman());
        profile.setBplFamily(request.getBplFamily());
        profile.setRationCardType(request.getRationCardType());
        profile.setLandHolding(request.getLandHolding());
        profile.setNationality(request.getNationality());

        profile = userProfileRepository.save(profile);
        return mapToResponse(profile);
    }

    @Override
    public UserProfileResponse getProfile() {

        User user = getCurrentUser();

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        return mapToResponse(profile);
    }

    @Override
    public UserProfileResponse updateProfile(UserProfileRequest request) {

        User user = getCurrentUser();

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        profile.setAge(request.getAge());
        profile.setGender(request.getGender());
        profile.setOccupation(request.getOccupation());
        profile.setAnnualIncome(request.getAnnualIncome());
        profile.setCategory(request.getCategory());
        profile.setEducationLevel(request.getEducationLevel());
        profile.setStudent(request.getStudent());
        profile.setFarmer(request.getFarmer());
        profile.setDisability(request.getDisability());
        profile.setMaritalStatus(request.getMaritalStatus());
        profile.setEmploymentStatus(request.getEmploymentStatus());
        profile.setFamilySize(request.getFamilySize());
        profile.setMinorityStatus(request.getMinorityStatus());
        profile.setExServiceman(request.getExServiceman());
        profile.setBplFamily(request.getBplFamily());
        profile.setRationCardType(request.getRationCardType());
        profile.setLandHolding(request.getLandHolding());
        profile.setNationality(request.getNationality());

        profile = userProfileRepository.save(profile);
        return mapToResponse(profile);
    }

    private User getCurrentUser() {

        Object principal = SecurityContextHolder.getContext()
                .getAuthentication()
                .getPrincipal();

        String email;

        if (principal instanceof UserDetails userDetails) {
            email = userDetails.getUsername();
        } else {
            email = principal.toString();
        }

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    private UserProfileResponse mapToResponse(UserProfile profile) {

        User user = profile.getUser();

        return UserProfileResponse.builder()
                .id(profile.getId())
                .fullName(user.getFullName())
                .email(user.getEmail())
                .phone(user.getPhone())
                .age(profile.getAge())
                .gender(profile.getGender())
                .occupation(profile.getOccupation())
                .annualIncome(profile.getAnnualIncome())
                .category(profile.getCategory())
                .state(user.getState())
                .district(user.getDistrict())
                .educationLevel(profile.getEducationLevel())
                .student(profile.getStudent())
                .farmer(profile.getFarmer())
                .disability(profile.getDisability())
                .maritalStatus(profile.getMaritalStatus())
                .employmentStatus(profile.getEmploymentStatus())
                .familySize(profile.getFamilySize())
                .minorityStatus(profile.getMinorityStatus())
                .exServiceman(profile.getExServiceman())
                .bplFamily(profile.getBplFamily())
                .rationCardType(profile.getRationCardType())
                .landHolding(profile.getLandHolding())
                .nationality(profile.getNationality())
                .build();
    }
}