package com.server.jobland.entity;

import java.time.LocalDateTime;
import java.util.Locale.Category;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;

import com.server.jobland.lib.enums.Country;
import com.server.jobland.lib.enums.MemberFeatured;
import com.server.jobland.lib.enums.MemberStatus;
import com.server.jobland.lib.enums.MemberType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@DynamicInsert
@Table(name = "Members")
public class Member {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "VARCHAR(36)")
    private String id;

    @Column(nullable = false, unique = true)
    private String memberNick;

    @Column(nullable = false)
    private String memberPassword;

    @Column(nullable = false, unique = true)
    private String memberPhone;

    @Column(nullable = false, columnDefinition = "VARCHAR(20)")
    @Enumerated(EnumType.STRING)
    private MemberType memberType;

    @Column(columnDefinition = "INT DEFAULT 0")
    private Integer memberAge;

    @Column(columnDefinition = "INT DEFAULT 0")
    private Integer memberViews;

    @Column(nullable = false, columnDefinition = "VARCHAR(20) DEFAULT 'ACTIVE'")
    @Enumerated(EnumType.STRING)
    private MemberStatus memberStatus;

    @Column(unique = true)
    private String memberEmail;

    private String memberImage;

    private String memberWebsite;

    private String memberTeamSize;

    @Column(nullable = false, columnDefinition = "VARCHAR(24)")
    @Enumerated(EnumType.STRING)
    private Country memberCountry;

    private String memberCity;

    private String memberDescription;

    private Double memberSalary;

    private String memberExperience;

    private String memberLanguage;

    private String memberHourRate;

    @Column(nullable = false, columnDefinition = "VARCHAR(20)")
    @Enumerated(EnumType.STRING)
    private Category memberCategory;

    @Column(nullable = false, columnDefinition = "VARCHAR(20) DEFAULT 'NO'")
    @Enumerated(EnumType.STRING)
    private MemberFeatured memberFeatured;

    @Column(columnDefinition = "INT DEFAULT 0")
    private Integer activeJobs;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;
}
