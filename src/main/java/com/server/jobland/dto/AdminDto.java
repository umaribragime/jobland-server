package com.server.jobland.dto;

import com.server.jobland.lib.enums.CategoryType;
import com.server.jobland.lib.enums.Country;
import com.server.jobland.lib.enums.JobLevel;
import com.server.jobland.lib.enums.JobSort;
import com.server.jobland.lib.enums.JobStatus;
import com.server.jobland.lib.enums.JobType;
import com.server.jobland.lib.enums.MemberFeatured;
import com.server.jobland.lib.enums.MemberSort;
import com.server.jobland.lib.enums.MemberStatus;
import com.server.jobland.lib.enums.MemberType;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

public class AdminDto {

    @Data
    public static class MembersInquiryByAdmin {
        @NotNull
        @Min(1)
        Integer page;

        @NotNull
        @Min(1)
        Integer limit;

        MemberSort sort;

        MemberType memberType;

        CategoryType memberCategory;

        MemberFeatured memberFeatured;

        MemberStatus memberStatus;

        MemberStatus memberStatus2;

        String search;

    }

    @Data
    public static class MemberUpdateByAdmin {
        MemberStatus memberStatus;
        MemberType memberType;
        MemberFeatured memberFeatured;
    }

    @Data
    public static class JobsInquiryByAdmin {

        @NotNull
        @Min(1)
        Integer page;

        @NotNull
        @Min(1)
        Integer limit;

        String companyId;

        JobType jobType;

        CategoryType jobCategory;

        JobLevel jobLevel;

        Country jobCountry;

        JobStatus jobStatus;

        String search;

        JobSort jobSort;

    }

    @Data
    public static class JobUpdateByAdmin {
        @NotNull
        JobStatus jobStatus;
    }

}
