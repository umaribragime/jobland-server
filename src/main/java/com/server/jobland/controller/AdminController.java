package com.server.jobland.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    @GetMapping("/list")
    public Object getMembersByAdmin() {
        return "Get Members By Admin API";
    }

    @PostMapping("/update/{id}")
    public Object postMembersByAdmin() {
        return "Post Members By Admin API";
    }
}
