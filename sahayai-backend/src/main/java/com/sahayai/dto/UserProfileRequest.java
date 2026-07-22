package com.sahayai.dto;

import com.sahayai.enums.Category;
import com.sahayai.enums.EducationLevel;
import com.sahayai.enums.EmploymentStatus;
import com.sahayai.enums.Gender;
import com.sahayai.enums.MaritalStatus;
import com.sahayai.enums.Occupation;
import com.sahayai.enums.RationCardType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Data;

@Data
public class UserProfileRequest {

    @NotNull(message = "Age is required")
    @Positive(message = "Age must be greater than 0")
    private Integer age;

    @NotNull(message = "Gender is required")
    private Gender gender;

    @NotNull(message = "Occupation is required")
    private Occupation occupation;

    @NotNull(message = "Annual income is required")
    @PositiveOrZero(message = "Annual income cannot be negative")
    private Double annualIncome;

    @NotNull(message = "Category is required")
    private Category category;

    @NotNull(message = "Education level is required")
    private EducationLevel educationLevel;

    @NotNull(message = "Student status is required")
    private Boolean student;

    @NotNull(message = "Farmer status is required")
    private Boolean farmer;

    @NotNull(message = "Disability status is required")
    private Boolean disability;

    @NotNull(message = "Marital status is required")
    private MaritalStatus maritalStatus;

    @NotNull(message = "Employment status is required")
    private EmploymentStatus employmentStatus;

    @NotNull(message = "Family size is required")
    @Positive(message = "Family size must be greater than 0")
    private Integer familySize;

    @NotNull(message = "Minority status is required")
    private Boolean minorityStatus;

    @NotNull(message = "Ex-serviceman status is required")
    private Boolean exServiceman;

    @NotNull(message = "BPL family status is required")
    private Boolean bplFamily;

    @NotNull(message = "Ration card type is required")
    private RationCardType rationCardType;

    @NotNull(message = "Land holding is required")
    @PositiveOrZero(message = "Land holding cannot be negative")
    private Double landHolding;

    @NotBlank(message = "Nationality is required")
    private String nationality;
}