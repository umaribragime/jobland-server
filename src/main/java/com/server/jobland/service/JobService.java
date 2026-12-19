package com.server.jobland.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.server.jobland.dto.CompanyDto;
import com.server.jobland.entity.Job;
import com.server.jobland.lib.AppErrors;
import com.server.jobland.lib.AppUtils;
import com.server.jobland.repository.JobRepository;
import com.server.jobland.security.SecurityUtils;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobService {
    private final JobRepository jobRepository;
    private final SecurityUtils securityUtils;
    private final MemberService memberService;

    @Transactional
    public Job createJob(CompanyDto.JobCreate data) {
        try {
            Job newJob = new Job();
            String companyId = securityUtils.getCurrentUser().getId();

            newJob.setCompanyId(companyId);
            AppUtils.copyNonNull(data, newJob);

            Job result = jobRepository.save(newJob);
            memberService.updateActiveJobCounts(companyId, 1);

            return result;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, AppErrors.FAILED_TO_CREATE);
        }
    }
}
