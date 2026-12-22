package com.server.jobland.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

public class ApplicationDto {
    @Data
    public static class SubmitApplication {
        @NotNull
        private String jobId;
    }

}
