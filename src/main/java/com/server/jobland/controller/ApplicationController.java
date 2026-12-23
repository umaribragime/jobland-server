package com.server.jobland.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.server.jobland.dto.ApplicationDto;
import com.server.jobland.service.ApplicationService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/application")
@PreAuthorize("isAuthenticated()")
public class ApplicationController {
    private final ApplicationService applicationService;

    @PostMapping("/submit")
    public ResponseEntity<Object> submitApplication(@Valid @RequestBody ApplicationDto.SubmitApplication body) {
        Object result = applicationService.submitApplication(body);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PostMapping("/delete/{id}")
    public ResponseEntity<Object> deleteApplication(@PathVariable("id") String id) {
        Object result = applicationService.deleteApplication(id);

        return ResponseEntity.ok(result);
    }

    @GetMapping("/list")
    public ResponseEntity<Object> getApplications(@Valid ApplicationDto.ApplicationInquiry body) {
        Object result = applicationService.getApplications(body);
        return ResponseEntity.ok(result);
    }

}
