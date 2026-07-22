package com.sahayai.serviceImpl;

import com.sahayai.dto.RecommendationHistoryResponse;
import com.sahayai.dto.RecommendationRequest;
import com.sahayai.dto.RecommendationResponse;
import com.sahayai.entity.RecommendationHistory;
import com.sahayai.entity.Scheme;
import com.sahayai.entity.User;
import com.sahayai.exception.ResourceNotFoundException;
import com.sahayai.repository.RecommendationHistoryRepository;
import com.sahayai.repository.SchemeRepository;
import com.sahayai.repository.UserRepository;
import com.sahayai.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.sahayai.service.GroqService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecommendationServiceImpl implements RecommendationService {

    private final RecommendationHistoryRepository recommendationHistoryRepository;
    private final UserRepository userRepository;
    private final SchemeRepository schemeRepository;
    private final GroqService groqService;

    @Override
    public List<RecommendationHistoryResponse> getRecommendationHistory(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        return recommendationHistoryRepository.findByUser(user)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<RecommendationResponse> getRecommendations(String email) {
        return Collections.emptyList();
    }

    private RecommendationHistoryResponse mapToResponse(RecommendationHistory history) {

        return RecommendationHistoryResponse.builder()
                .schemeName(history.getScheme().getSchemeName())
                .confidenceScore(history.getConfidenceScore())
                .recommendedAt(history.getRecommendedAt())
                .build();
    }

    @Override
    public List<RecommendationResponse> filterSchemes(RecommendationRequest request) {

        List<Scheme> schemes = schemeRepository.findByStateOrState(
                request.getState(), "India");

        schemes = schemes.stream()
                .filter(scheme -> {

                    // Income
                    if (scheme.getMinIncome() != null &&
                            request.getAnnualIncome() < scheme.getMinIncome())
                        return false;

                    if (scheme.getMaxIncome() != null &&
                            request.getAnnualIncome() > scheme.getMaxIncome())
                        return false;

                    // Gender
                    if (scheme.getGender() != null &&
                            (request.getGender() == null ||
                             !scheme.getGender().name().equalsIgnoreCase(request.getGender())))
                        return false;

                    // Category
                    if (scheme.getCategory() != null &&
                            (request.getCategory() == null ||
                             !scheme.getCategory().name().equalsIgnoreCase(request.getCategory())))
                        return false;

                    // Occupation
                    if (scheme.getOccupation() != null &&
                            (request.getOccupation() == null ||
                             !scheme.getOccupation().name().equalsIgnoreCase(request.getOccupation())))
                        return false;

                    // Education
                    if (scheme.getEducationLevel() != null &&
                            (request.getEducationLevel() == null ||
                             !scheme.getEducationLevel().name().equalsIgnoreCase(request.getEducationLevel())))
                        return false;

                    // Student
                    if (Boolean.TRUE.equals(scheme.getStudentEligible()) &&
                            !Boolean.TRUE.equals(request.getStudent()))
                        return false;

                    // Farmer
                    if (Boolean.TRUE.equals(scheme.getFarmerEligible()) &&
                            !Boolean.TRUE.equals(request.getFarmer()))
                        return false;

                    // Disability
                    if (Boolean.TRUE.equals(scheme.getDisabilityEligible()) &&
                            !Boolean.TRUE.equals(request.getDisability()))
                        return false;

                    // Minority
                    if (Boolean.TRUE.equals(scheme.getMinorityEligible()) &&
                            !Boolean.TRUE.equals(request.getMinority()))
                        return false;

                    // BPL
                    if (Boolean.TRUE.equals(scheme.getBplEligible()) &&
                            !Boolean.TRUE.equals(request.getBpl()))
                        return false;

                    return true;
                })
                .toList();

        return schemes.stream()
                .collect(Collectors.toMap(
                        Scheme::getSchemeName,
                        scheme -> scheme,
                        (a, b) -> a
                ))
                .values()
                .stream()
                .map(scheme -> {

                    List<String> reasons = new ArrayList<>();

                    reasons.add("Eligible based on your state");

                    if (scheme.getGender() != null)
                        reasons.add("Matches your gender");

                    if (scheme.getOccupation() != null)
                        reasons.add("Matches your occupation");

                    if (scheme.getEducationLevel() != null)
                        reasons.add("Matches your education level");

                    if (scheme.getCategory() != null)
                        reasons.add("Matches your category");

                    if (Boolean.TRUE.equals(scheme.getStudentEligible()))
                        reasons.add("Eligible as a student");

                    if (Boolean.TRUE.equals(scheme.getFarmerEligible()))
                        reasons.add("Eligible as a farmer");

                    if (Boolean.TRUE.equals(scheme.getDisabilityEligible()))
                        reasons.add("Eligible under disability criteria");

                    if (Boolean.TRUE.equals(scheme.getMinorityEligible()))
                        reasons.add("Eligible under minority criteria");

                    if (Boolean.TRUE.equals(scheme.getBplEligible()))
                        reasons.add("Eligible under BPL criteria");

                    String prompt = """
                        You are an AI assistant for Indian Government Schemes.

                        User Details:
                        State: %s
                        Gender: %s
                        Category: %s
                        Occupation: %s
                        Education: %s
                        Annual Income: %.2f

                        Scheme Name: %s

                        Scheme Description:
                        %s

                        Explain in simple English:
                        1. Why this user is eligible.
                        2. Main benefits of the scheme.
                        3. How to apply.

                        Keep the answer within 100 words.
                        """.formatted(
                                request.getState(),
                                request.getGender(),
                                request.getCategory(),
                                request.getOccupation(),
                                request.getEducationLevel(),
                                request.getAnnualIncome(),
                                scheme.getSchemeName(),
                                scheme.getDescription()
                        );

                        String aiExplanation = groqService.askAI(prompt);
                    
                        return new RecommendationResponse(
                                scheme.getSchemeName(),
                                reasons,
                                aiExplanation,
                                scheme.getOfficialLink()
                        );
                })
                .toList();
    }
}