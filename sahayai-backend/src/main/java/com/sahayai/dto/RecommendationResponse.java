package com.sahayai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecommendationResponse {

    private String schemeName;
    private List<String> reasons;
    private String aiExplanation;
    private String officialLink;

}