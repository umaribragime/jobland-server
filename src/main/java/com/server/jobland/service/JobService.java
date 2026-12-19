package com.server.jobland.service;

import org.springframework.stereotype.Service;

import com.server.jobland.repository.JobRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobService {
    private final JobRepository jobRepository;

}
