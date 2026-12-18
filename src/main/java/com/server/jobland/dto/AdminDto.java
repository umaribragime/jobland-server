package com.server.jobland.dto;

import com.server.jobland.lib.enums.CategoryType;
import com.server.jobland.lib.enums.MemberFeatured;
import com.server.jobland.lib.enums.MemberSort;
import com.server.jobland.lib.enums.MemberStatus;
import com.server.jobland.lib.enums.MemberType;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

public class AdminDto {

    @Data
    public static class AdminInquiry {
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
    public static class AdminMemberUpdate {
        MemberStatus memberStatus;
        MemberType memberType;
        MemberFeatured memberFeatured;
    }

}
