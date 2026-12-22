package com.server.jobland.service;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.server.jobland.entity.Application;
import com.server.jobland.entity.Job;
import com.server.jobland.lib.AppErrors;
import com.server.jobland.repository.ApplicationRepository;
import com.server.jobland.security.SecurityUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final SecurityUtils securityUtils;
    private final JobService jobService;

    public Map<String, Boolean> submitApplication(String id) {
        Job job = jobService.getJob(id);
        String candidateId = securityUtils.getCurrentUser().getId();
        Optional<Application> existApplication = applicationRepository.findByJobIdAndCandidateId(id, candidateId);
        if (!existApplication.isPresent()) {
            Application newApplication = new Application();
            newApplication.setCompanyId(job.getCompanyId());
            newApplication.setJobId(id);
            newApplication.setCandidateId(candidateId);
            applicationRepository.save(newApplication);
            return Map.of("Application submitted", true);
        } else {
            throw new ResponseStatusException(HttpStatus.CONFLICT, AppErrors.EXISTING_RECORD);
        }

    }
}
