package com.server.jobland.dto;

import java.time.LocalDate;

import com.server.jobland.lib.enums.BackgroundType;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

public class BackgroundDto {

    @Data
    public static class createBackground {
        @NotNull
        private BackgroundType backType;
        @NotBlank
        private String backName;
        @NotBlank
        private String backDesc;
        @NotNull
        private LocalDate starDate;
        @NotNull
        private LocalDate endDate;
    }

    @Data
    public static class updateBackground {
        private BackgroundType backType;
        private String backName;
        private String backDesc;
        private LocalDate starDate;
        private LocalDate endDate;
    }

}
