package com.server.jobland.dto;

import com.server.jobland.lib.enums.CategoryType;
import com.server.jobland.lib.enums.Country;
import com.server.jobland.lib.enums.JobLevel;
import com.server.jobland.lib.enums.JobSort;
import com.server.jobland.lib.enums.JobType;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

public class JobDto {

    @Data
    public static class JobInquiry {

        @NotNull
        @Min(1)
        Integer page;

        @NotNull
        @Min(1)
        Integer limit;

        JobSort jobSort;

        String companyId;

        JobType jobType;

        JobLevel jobLevel;

        Country jobCountry;

        CategoryType jobCategory;

        String search;

    }

}
