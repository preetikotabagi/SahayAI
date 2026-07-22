package com.sahayai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class EligibilityResponse {

    private String schemeName;
    private boolean eligible;
    private int eligibilityScore;
    private List<String> matchedCriteria;
    private List<String> missingCriteria;
}