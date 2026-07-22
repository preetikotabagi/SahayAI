package com.sahayai.serviceImpl;

import com.sahayai.entity.Scheme;
import com.sahayai.entity.User;
import com.sahayai.entity.UserProfile;
import com.sahayai.repository.SchemeRepository;
import com.sahayai.repository.UserProfileRepository;
import com.sahayai.repository.UserRepository;
import com.sahayai.service.SchemeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.sahayai.dto.RecommendationResponse;
import java.util.ArrayList;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SchemeServiceImpl implements SchemeService {

    private final SchemeRepository schemeRepository;
    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;

    @Override
    public Scheme createScheme(Scheme scheme) {
        return schemeRepository.save(scheme);
    }

    @Override
    public List<Scheme> getAllSchemes() {
        return schemeRepository.findAll();
    }

    @Override
    public Scheme getSchemeById(Long id) {
        return schemeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Scheme not found"));
    }

    @Override
    public Scheme updateScheme(Long id, Scheme scheme) {

        Scheme existingScheme = getSchemeById(id);

        existingScheme.setSchemeName(scheme.getSchemeName());
        existingScheme.setDescription(scheme.getDescription());
        existingScheme.setState(scheme.getState());
        existingScheme.setCategory(scheme.getCategory());
        existingScheme.setGender(scheme.getGender());
        existingScheme.setOccupation(scheme.getOccupation());
        existingScheme.setEducationLevel(scheme.getEducationLevel());
        existingScheme.setMinIncome(scheme.getMinIncome());
        existingScheme.setMaxIncome(scheme.getMaxIncome());
        existingScheme.setStudentEligible(scheme.getStudentEligible());
        existingScheme.setFarmerEligible(scheme.getFarmerEligible());
        existingScheme.setDisabilityEligible(scheme.getDisabilityEligible());
        existingScheme.setMinorityEligible(scheme.getMinorityEligible());
        existingScheme.setBplEligible(scheme.getBplEligible());
        existingScheme.setOfficialLink(scheme.getOfficialLink());

        return schemeRepository.save(existingScheme);
    }

    @Override
    public void deleteScheme(Long id) {
        Scheme scheme = getSchemeById(id);
        schemeRepository.delete(scheme);
    }

    @Override
    public List<Scheme> getRecommendedSchemes(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        List<Scheme> allSchemes = schemeRepository.findAll();

        return allSchemes.stream()
                .filter(scheme ->

                        // Income
                        profile.getAnnualIncome() >= scheme.getMinIncome()
                        && profile.getAnnualIncome() <= scheme.getMaxIncome()

                        // Category
                        && scheme.getCategory() == profile.getCategory()

                        // Gender
                        && scheme.getGender() == profile.getGender()

                        // Occupation
                        && scheme.getOccupation() == profile.getOccupation()

                        // Education
                        && scheme.getEducationLevel() == profile.getEducationLevel()

                        // State
                        && scheme.getState().equalsIgnoreCase(profile.getUser().getState())

                        // Student
                        && (!Boolean.TRUE.equals(profile.getStudent())
                            || Boolean.TRUE.equals(scheme.getStudentEligible()))

                        // Farmer
                        && (!Boolean.TRUE.equals(profile.getFarmer())
                            || Boolean.TRUE.equals(scheme.getFarmerEligible()))

                        // Disability
                        && (!Boolean.TRUE.equals(profile.getDisability())
                            || Boolean.TRUE.equals(scheme.getDisabilityEligible()))

                        // Minority
                        && (!Boolean.TRUE.equals(profile.getMinorityStatus())
                            || Boolean.TRUE.equals(scheme.getMinorityEligible()))

                        // BPL
                        && (!Boolean.TRUE.equals(profile.getBplFamily())
                            || Boolean.TRUE.equals(scheme.getBplEligible()))
                )
                .toList();
    }

    @Override
    public List<RecommendationResponse> getRecommendationWithReasons(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Profile not found"));

        List<RecommendationResponse> response = new ArrayList<>();

        for (Scheme scheme : schemeRepository.findAll()) {

            List<String> reasons = new ArrayList<>();

            boolean eligible = true;

            // Income
            if (profile.getAnnualIncome() >= scheme.getMinIncome()
                    && profile.getAnnualIncome() <= scheme.getMaxIncome()) {
                reasons.add("Annual income is within the eligible range.");
            } else {
                eligible = false;
            }

            // Category
            if (scheme.getCategory() == profile.getCategory()) {
                reasons.add("Category matches.");
            } else {
                eligible = false;
            }

            // Gender
            if (scheme.getGender() == profile.getGender()) {
                reasons.add("Gender matches.");
            } else {
                eligible = false;
            }

            // Occupation
            if (scheme.getOccupation() == profile.getOccupation()) {
                reasons.add("Occupation matches.");
            } else {
                eligible = false;
            }

            // Education
            if (scheme.getEducationLevel() == profile.getEducationLevel()) {
                reasons.add("Education level matches.");
            } else {
                eligible = false;
            }

            // State
            if (scheme.getState().equalsIgnoreCase(profile.getUser().getState())) {
                reasons.add("Applicable in your state.");
            } else {
                eligible = false;
            }

            // Student
            if (!Boolean.TRUE.equals(profile.getStudent())
                    || Boolean.TRUE.equals(scheme.getStudentEligible())) {
                reasons.add("Student eligibility satisfied.");
            } else {
                eligible = false;
            }

            // Farmer
            if (!Boolean.TRUE.equals(profile.getFarmer())
                    || Boolean.TRUE.equals(scheme.getFarmerEligible())) {
                reasons.add("Farmer eligibility satisfied.");
            } else {
                eligible = false;
            }

            // Disability
            if (!Boolean.TRUE.equals(profile.getDisability())
                    || Boolean.TRUE.equals(scheme.getDisabilityEligible())) {
                reasons.add("Disability eligibility satisfied.");
            } else {
                eligible = false;
            }

            // Minority
            if (!Boolean.TRUE.equals(profile.getMinorityStatus())
                    || Boolean.TRUE.equals(scheme.getMinorityEligible())) {
                reasons.add("Minority eligibility satisfied.");
            } else {
                eligible = false;
            }

            // BPL
            if (!Boolean.TRUE.equals(profile.getBplFamily())
                    || Boolean.TRUE.equals(scheme.getBplEligible())) {
                reasons.add("BPL eligibility satisfied.");
            } else {
                eligible = false;
            }

            if (eligible) {
                response.add(new RecommendationResponse(
                    scheme.getSchemeName(),
                    reasons,
                    "",
                    scheme.getOfficialLink()
                ));
            }
        }

        return response;
    }

    @Override
    public List<Scheme> searchSchemes(String schemeName) {
        return schemeRepository.findBySchemeNameContainingIgnoreCase(schemeName);
    }

    @Override
    public List<Scheme> getSchemesByState(String state) {
        return schemeRepository.findByStateIgnoreCase(state);
    }
}