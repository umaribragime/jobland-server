package com.server.jobland.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.server.jobland.dto.CompanyDto;
import com.server.jobland.entity.Job;
import com.server.jobland.service.JobService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/company")
@PreAuthorize("hasRole('COMPANY')")
public class CompanyController {
    private final JobService jobService;

    @PostMapping("/job/create")
    public ResponseEntity<Object> createJob(@Valid @RequestBody CompanyDto.JobCreate body) {
        Job result = jobService.createJob(body);
        return ResponseEntity.ok(result);
    }

}
