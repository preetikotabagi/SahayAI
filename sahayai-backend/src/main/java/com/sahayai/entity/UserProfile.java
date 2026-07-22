package com.sahayai.entity;

import com.sahayai.enums.Category;
import com.sahayai.enums.EducationLevel;
import com.sahayai.enums.EmploymentStatus;
import com.sahayai.enums.Gender;
import com.sahayai.enums.MaritalStatus;
import com.sahayai.enums.Occupation;
import com.sahayai.enums.RationCardType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private Integer age;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    private Occupation occupation;

    private Double annualIncome;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Enumerated(EnumType.STRING)
    private EducationLevel educationLevel;

    private Boolean student;

    private Boolean farmer;

    private Boolean disability;

    @Enumerated(EnumType.STRING)
    private MaritalStatus maritalStatus;

    @Enumerated(EnumType.STRING)
    private EmploymentStatus employmentStatus;

    private Integer familySize;

    private Boolean minorityStatus;

    private Boolean exServiceman;

    private Boolean bplFamily;

    @Enumerated(EnumType.STRING)
    private RationCardType rationCardType;

    private Double landHolding;

    private String nationality;
}