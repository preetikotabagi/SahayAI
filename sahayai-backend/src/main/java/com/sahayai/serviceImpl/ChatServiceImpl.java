package com.sahayai.serviceImpl;

import com.sahayai.dto.ChatResponse;
import com.sahayai.entity.Scheme;
import com.sahayai.entity.User;
import com.sahayai.entity.UserProfile;
import com.sahayai.repository.SchemeRepository;
import com.sahayai.repository.UserProfileRepository;
import com.sahayai.repository.UserRepository;
import com.sahayai.service.ChatService;
import com.sahayai.service.GroqService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.sahayai.service.EligibilityService;
import com.sahayai.entity.RecommendationHistory;
import com.sahayai.repository.RecommendationHistoryRepository;
import java.time.LocalDateTime;
import com.sahayai.exception.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class ChatServiceImpl implements ChatService {

    private final UserRepository userRepository;
    private final UserProfileRepository userProfileRepository;
    private final SchemeRepository schemeRepository;
    private final EligibilityService eligibilityService;
    private final GroqService groqService;
    private final RecommendationHistoryRepository recommendationHistoryRepository;

    @Override
    public ChatResponse askQuestion(String question, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        UserProfile profile = userProfileRepository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));

        var schemes = eligibilityService.getEligibleSchemes(email);

        for (Scheme scheme : schemes) {

            int score = eligibilityService.calculateScore(email, scheme);

            RecommendationHistory history = recommendationHistoryRepository
                    .findByUserAndScheme(user, scheme)
                    .orElse(
                            RecommendationHistory.builder()
                                    .user(user)
                                    .scheme(scheme)
                                    .build()
                    );

            history.setConfidenceScore((double) score);
            history.setRecommendedAt(LocalDateTime.now());

            recommendationHistoryRepository.save(history);
        }

        StringBuilder schemeDetails = new StringBuilder();

        for (Scheme scheme : schemes) {

            schemeDetails.append("""
                    
Scheme Name: %s
Description: %s
State: %s
Category: %s
Min Income: %s
Max Income: %s
Occupation: %s
Education: %s
Student Eligible: %s
Farmer Eligible: %s
Disability Eligible: %s
BPL Eligible: %s
Official Link: %s

--------------------------------------------

""".formatted(
                    scheme.getSchemeName(),
                    scheme.getDescription(),
                    scheme.getState(),
                    scheme.getCategory(),
                    scheme.getMinIncome(),
                    scheme.getMaxIncome(),
                    scheme.getOccupation(),
                    scheme.getEducationLevel(),
                    scheme.getStudentEligible(),
                    scheme.getFarmerEligible(),
                    scheme.getDisabilityEligible(),
                    scheme.getBplEligible(),
                    scheme.getOfficialLink()
            ));
        }

        String prompt = """
You are SahayAI, an AI assistant for Indian Government Schemes.

User Details:
Name: %s
State: %s
District: %s
Category: %s
Gender: %s
Occupation: %s
Education: %s
Annual Income: %.2f
Student: %s
Farmer: %s
Disability: %s
BPL: %s

Eligible Schemes:
%s

User Question:
%s

Instructions:
1. Answer ONLY using the schemes listed above.
2. Never invent or recommend any other government scheme.
3. If none of the listed schemes match, politely say no suitable scheme is available.
4. Explain benefits in simple English.
5. Keep the answer concise and user-friendly.
""".formatted(
                user.getFullName(),
                profile.getUser().getState(),
                profile.getUser().getDistrict(),
                profile.getCategory(),
                profile.getGender(),
                profile.getOccupation(),
                profile.getEducationLevel(),
                profile.getAnnualIncome(),
                profile.getStudent(),
                profile.getFarmer(),
                profile.getDisability(),
                profile.getBplFamily(),
                schemeDetails.toString(),
                question
        );

        String answer = groqService.askAI(prompt);

        return new ChatResponse(answer);
    }
}