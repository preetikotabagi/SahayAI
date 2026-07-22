package com.sahayai.entity;

import com.sahayai.enums.Category;
import com.sahayai.enums.EducationLevel;
import com.sahayai.enums.Gender;
import com.sahayai.enums.Occupation;
import jakarta.persistence.*;
import com.sahayai.enums.SchemeType;
import lombok.*;

@Entity
@Table(name = "schemes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Scheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String schemeName;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String state;

    @Enumerated(EnumType.STRING)
    private Category category;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    private Occupation occupation;

    @Enumerated(EnumType.STRING)
    private EducationLevel educationLevel;

    private Double minIncome;

    private Double maxIncome;

    private Boolean studentEligible;

    private Boolean farmerEligible;

    private Boolean disabilityEligible;

    private Boolean minorityEligible;

    private Boolean bplEligible;

    private String officialLink;

    @Enumerated(EnumType.STRING)
    private SchemeType schemeType;

    private String ministry;

    @Column(columnDefinition = "TEXT")
    private String benefits;

    @Column(columnDefinition = "TEXT")
    private String documentsRequired;

    @Column(columnDefinition = "TEXT")
    private String applicationProcess;

    @Column(columnDefinition = "TEXT")
    private String exclusions;

}