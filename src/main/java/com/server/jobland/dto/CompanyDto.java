package com.server.jobland.dto;

import com.server.jobland.lib.enums.CategoryType;
import com.server.jobland.lib.enums.Country;
import com.server.jobland.lib.enums.JobLevel;
import com.server.jobland.lib.enums.JobStatus;
import com.server.jobland.lib.enums.JobType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

public class CompanyDto {

    @Data
    public static class JobCreate {
        @NotBlank
        private String jobTitle;
        @NotBlank
        private String jobDesc;
        @NotNull
        private JobType jobType;
        @NotBlank
        private String jobRequirement;
        @NotBlank
        private String jobExperties;
        @NotNull
        private Country jobCountry;
        @NotBlank
        private String jobCity;
        @NotBlank
        private String jobAdderses;
        @NotBlank
        private String jobSalary;
        @NotNull
        private JobLevel jobLevel;
        @NotBlank
        private String jobExperience;
        @NotNull
        private Double jobHourRate;
        @NotBlank
        private String jobDeadline;
        @NotNull
        private CategoryType jobCategory;

    }

    @Data
    public static class UpdateJob {
        private String jobTitle;
        private String jobDesc;
        private JobType jobType;
        private String jobRequirement;
        private String jobExperties;
        private Country jobCountry;
        private String jobCity;
        private String jobAdderses;
        private String jobSalary;
        private JobLevel jobLevel;
        private String jobExperience;
        private Double jobHourRate;
        private String jobDeadline;
        private CategoryType jobCategory;
        private JobStatus jobStatus;

    }
}
