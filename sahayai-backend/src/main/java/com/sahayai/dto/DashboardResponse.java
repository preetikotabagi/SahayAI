package com.sahayai.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DashboardResponse {

    private Long totalUsers;
    private Long totalSchemes;
    private Long totalApplications;
    private Long totalFavorites;
}