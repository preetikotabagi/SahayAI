package com.sahayai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AdminDashboardResponse {

    private Long totalUsers;
    private Long totalSchemes;
    private Long totalApplications;
    private Long underReviewApplications;
    private Long approvedApplications;
    private Long rejectedApplications;
}