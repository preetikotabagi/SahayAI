package com.sahayai.dto;

import com.sahayai.enums.Category;
import com.sahayai.enums.EducationLevel;
import com.sahayai.enums.EmploymentStatus;
import com.sahayai.enums.Gender;
import com.sahayai.enums.MaritalStatus;
import com.sahayai.enums.Occupation;
import com.sahayai.enums.RationCardType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserProfileResponse {

    private Long id;

    private String fullName;
    private String email;
    private String phone;

    private Integer age;
    private Gender gender;
    private Occupation occupation;
    private Double annualIncome;
    private Category category;

    private String state;
    private String district;

    private EducationLevel educationLevel;

    private Boolean student;
    private Boolean farmer;
    private Boolean disability;

    private MaritalStatus maritalStatus;
    private EmploymentStatus employmentStatus;

    private Integer familySize;

    private Boolean minorityStatus;
    private Boolean exServiceman;
    private Boolean bplFamily;

    private RationCardType rationCardType;

    private Double landHolding;

    private String nationality;
}