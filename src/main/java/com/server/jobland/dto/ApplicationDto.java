package com.server.jobland.dto;

import com.server.jobland.lib.enums.ApplicationStatus;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

public class ApplicationDto {
    @Data
    public static class SubmitApplication {
        @NotNull
        private String jobId;
    }

    @Data
    public static class ApplicationInquiry {
        @NotNull
        @Min(1)
        private Integer page;

        @NotNull
        @Min(1)
        private Integer limit;

        private ApplicationStatus applicationStatus;
    }

    @Data
    public static class UpdateStatus {
        @NotNull
        ApplicationStatus applicationStatus;
    }
}
