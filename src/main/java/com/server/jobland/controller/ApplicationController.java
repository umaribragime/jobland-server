package com.server.jobland.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.server.jobland.service.ApplicationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/application")
@PreAuthorize("isAuthenticated()")
public class ApplicationController {
    private final ApplicationService applicationService;

    @PostMapping("/submit/{id}")
    public ResponseEntity<Object> submitApplication(@PathVariable("id") String id) {
        Object result = applicationService.submitApplication(id);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

}
