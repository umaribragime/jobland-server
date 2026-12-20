package com.server.jobland.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.server.jobland.dto.JobDto;
import com.server.jobland.entity.Job;
import com.server.jobland.service.JobService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/job")
public class JobController {
    private final JobService jobService;

    @GetMapping("/list")
    public ResponseEntity<Object> getJobs(@Valid JobDto.JobInquiry body) {
        Map<String, Object> result = jobService.getJobs(body);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Object> getMember(@PathVariable String id) {
        Job result = jobService.getJob(id);
        return ResponseEntity.ok(result);
    }
}
