package com.sahayai.serviceImpl;

import com.sahayai.dto.EligibilityResponse;
import com.sahayai.entity.Scheme;
import com.sahayai.entity.User;
import com.sahayai.entity.UserProfile;
import com.sahayai.repository.SchemeRepository;
import com.sahayai.repository.UserProfileRepository;
import com.sahayai.repository.UserRepository;
import com.sahayai.service.EligibilityService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.sahayai.exception.ResourceNotFoundException;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class EligibilityServiceImpl implements EligibilityService {

    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;
    private final SchemeRepository schemeRepository;

    @Override
    public EligibilityResponse checkEligibility(Long schemeId, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("User profile not found"));

        Scheme scheme = schemeRepository.findById(schemeId)
                .orElseThrow(() -> new ResourceNotFoundException("Scheme not found"));

        int score = 0;

        List<String> matchedCriteria = new ArrayList<>();
        List<String> missingCriteria = new ArrayList<>();

        // Income
        if (profile.getAnnualIncome() >= scheme.getMinIncome()
                && profile.getAnnualIncome() <= scheme.getMaxIncome()) {

            score += 20;
            matchedCriteria.add("Income is within the eligible range");
        } else {
            missingCriteria.add("Income is outside the eligible range");
        }

        // Category
        if (profile.getCategory() == scheme.getCategory()) {
            score += 10;
            matchedCriteria.add("Category matches");
        } else {
            missingCriteria.add("Category does not match");
        }

        // Gender
        if (profile.getGender() == scheme.getGender()) {
            score += 10;
            matchedCriteria.add("Gender matches");
        } else {
            missingCriteria.add("Gender does not match");
        }

        // Occupation
        if (profile.getOccupation() == scheme.getOccupation()) {
            score += 10;
            matchedCriteria.add("Occupation matches");
        } else {
            missingCriteria.add("Occupation does not match");
        }

        // Education
        if (profile.getEducationLevel() == scheme.getEducationLevel()) {
            score += 10;
            matchedCriteria.add("Education level matches");
        } else {
            missingCriteria.add("Education level does not match");
        }

        // State
        // State
        if (java.util.Objects.equals(
                profile.getUser().getState() == null ? null : profile.getUser().getState().toLowerCase(),
                scheme.getState() == null ? null : scheme.getState().toLowerCase())) {

            score += 10;
            matchedCriteria.add("State matches");
        } else {
            missingCriteria.add("State does not match");
        }

        // Student
        if (!Boolean.TRUE.equals(scheme.getStudentEligible())
                || Boolean.TRUE.equals(profile.getStudent())) {

            score += 10;
            matchedCriteria.add("Student eligibility satisfied");
        } else {
            missingCriteria.add("Applicant is not a student");
        }

        // Farmer
        if (!Boolean.TRUE.equals(scheme.getFarmerEligible())
                || Boolean.TRUE.equals(profile.getFarmer())) {

            score += 10;
            matchedCriteria.add("Farmer eligibility satisfied");
        } else {
            missingCriteria.add("Applicant is not a farmer");
        }

        // Disability
        if (!Boolean.TRUE.equals(scheme.getDisabilityEligible())
                || Boolean.TRUE.equals(profile.getDisability())) {

            score += 5;
            matchedCriteria.add("Disability criteria satisfied");
        } else {
            missingCriteria.add("Disability criteria not satisfied");
        }

        // BPL
        if (!Boolean.TRUE.equals(scheme.getBplEligible())
                || Boolean.TRUE.equals(profile.getBplFamily())) {

            score += 5;
            matchedCriteria.add("BPL criteria satisfied");
        } else {
            missingCriteria.add("BPL criteria not satisfied");
        }

        boolean eligible = score >= 70;

        return new EligibilityResponse(
                scheme.getSchemeName(),
                eligible,
                score,
                matchedCriteria,
                missingCriteria
        );
    }

    @Override
    public List<Scheme> getEligibleSchemes(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));

        List<Scheme> eligibleSchemes = new ArrayList<>();

        for (Scheme scheme : schemeRepository.findAll()) {

            int score = calculateScore(profile, scheme);

            if (score >= 70) {
                eligibleSchemes.add(scheme);
            }
        }

        return eligibleSchemes;
    }

    @Override
    public int calculateScore(String email, Scheme scheme) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));

        return calculateScore(profile, scheme);
    }

    private int calculateScore(UserProfile profile, Scheme scheme) {

        int score = 0;

        if (profile.getAnnualIncome() >= scheme.getMinIncome()
                && profile.getAnnualIncome() <= scheme.getMaxIncome()) score += 20;

        if (profile.getCategory() == scheme.getCategory()) score += 10;

        if (profile.getGender() == scheme.getGender()) score += 10;

        if (profile.getOccupation() == scheme.getOccupation()) score += 10;

        if (profile.getEducationLevel() == scheme.getEducationLevel()) score += 10;

        if (java.util.Objects.equals(
        profile.getUser().getState() == null ? null : profile.getUser().getState().toLowerCase(),
        scheme.getState() == null ? null : scheme.getState().toLowerCase())) score += 10;

        if (!Boolean.TRUE.equals(scheme.getStudentEligible())
                || Boolean.TRUE.equals(profile.getStudent())) score += 10;

        if (!Boolean.TRUE.equals(scheme.getFarmerEligible())
                || Boolean.TRUE.equals(profile.getFarmer())) score += 10;

        if (!Boolean.TRUE.equals(scheme.getDisabilityEligible())
                || Boolean.TRUE.equals(profile.getDisability())) score += 5;

        if (!Boolean.TRUE.equals(scheme.getBplEligible())
                || Boolean.TRUE.equals(profile.getBplFamily())) score += 5;

        return score;
    }
}