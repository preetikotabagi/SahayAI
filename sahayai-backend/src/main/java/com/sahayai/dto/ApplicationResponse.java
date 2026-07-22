package com.sahayai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;
import com.sahayai.entity.ApplicationStatus;

@Data
@AllArgsConstructor
public class ApplicationResponse {

    private Long applicationId;
    private String schemeName;
    private LocalDate appliedDate;
    private ApplicationStatus status;
}