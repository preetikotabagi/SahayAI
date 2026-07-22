package com.sahayai.dto;

import lombok.Data;

@Data
public class RecommendationRequest {

    private String state;

    private String gender;

    private String category;

    private String occupation;

    private String educationLevel;

    private Double annualIncome;

    private Boolean student;

    private Boolean farmer;

    private Boolean disability;

    private Boolean minority;

    private Boolean bpl;
}