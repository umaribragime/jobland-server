package com.server.jobland.service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.server.jobland.dto.ApplicationDto;
import com.server.jobland.dto.CompanyDto;
import com.server.jobland.entity.Application;
import com.server.jobland.entity.Job;
import com.server.jobland.lib.AppErrors;
import com.server.jobland.lib.enums.ApplicationStatus;
import com.server.jobland.lib.enums.MemberType;
import com.server.jobland.repository.ApplicationRepository;
import com.server.jobland.security.SecurityUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationService {
    private final ApplicationRepository applicationRepository;
    private final SecurityUtils securityUtils;
    private final JobService jobService;

    @Transactional
    public Object submitApplication(ApplicationDto.SubmitApplication data) {
        Job job = jobService.getJob(data.getJobId());
        String candidateId = securityUtils.getCurrentUser().getId();
        Boolean exists = applicationRepository.existsByJobIdAndCandidateId(job.getId(), candidateId);
        Boolean isCandidate = securityUtils.getCurrentUser().getMemberType() == MemberType.CANDIDATE ? true : false;

        if (exists) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, AppErrors.EXISTING_RECORD);
        } else if (!isCandidate) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, AppErrors.ACCESS_DENIED);
        }
        try {
            Application newApplication = new Application();
            newApplication.setCompanyId(job.getCompanyId());
            newApplication.setJobId(job.getId());
            newApplication.setCandidateId(candidateId);
            applicationRepository.save(newApplication);
            return applicationRepository.save(newApplication);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, AppErrors.FAILED_TO_CREATE);
        }
    }

    @Transactional
    public Map<String, Boolean> deleteApplication(String id) {
        String candidateId = securityUtils.getCurrentUser().getId();
        Application application = applicationRepository.findByIdAndCandidateId(id, candidateId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND));
        if (application.getApplicationStatus() != ApplicationStatus.SUBMITTED && application
                .getApplicationStatus() != ApplicationStatus.VIEWED) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, AppErrors.CANNOT_DELETE_APPLICATION);

        }
        applicationRepository.delete(application);
        return Map.of("success", true);
    }

    public Map<String, Object> getApplications(ApplicationDto.ApplicationInquiry query) {
        Integer page = query.getPage();
        Integer limit = query.getLimit();
        String candidateId = securityUtils.getCurrentUser().getId();

        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        PageRequest pageRequest = PageRequest.of(page - 1, limit, sort);

        Page<Application> applicationList = applicationRepository.findApplicationByFilters(
                candidateId,
                query.getApplicationStatus(),
                pageRequest);

        Map<String, Object> result = new HashMap<>();
        result.put("list", applicationList.getContent());
        result.put("total", applicationList.getTotalElements());
        result.put("pages", applicationList.getTotalPages());

        return result;
    }

    public Map<String, Object> getJobApplications(CompanyDto.CompanyApplicationsInquiry query) {
        Integer page = query.getPage();
        Integer limit = query.getLimit();
        String jobId = query.getJobId();
        ApplicationStatus status = query.getApplicationStatus();
        String companyId = securityUtils.getCurrentUser().getId();

        Sort sort = Sort.by(Sort.Direction.DESC, "createdAt");
        PageRequest pageRequest = PageRequest.of(page - 1, limit, sort);

        Page<Application> applicationList = applicationRepository.findCompanyApplications(
                companyId,
                jobId,
                status,
                pageRequest);

        Map<String, Object> stats = new HashMap<>();
        stats.put("applied", applicationRepository.countByJobIdAndCompanyId(jobId, companyId));
        stats.put("approved", applicationRepository.countByJobIdAndCompanyIdAndApplicationStatus(
                jobId, companyId, ApplicationStatus.APPROVED));
        stats.put("rejected", applicationRepository.countByJobIdAndCompanyIdAndApplicationStatus(
                jobId, companyId, ApplicationStatus.REJECTED));

        Map<String, Object> result = new HashMap<>();
        result.put("list", applicationList.getContent());
        result.put("total", applicationList.getTotalElements());
        result.put("stats", stats);
        return result;
    }

    @Transactional
    public Application updateApplicationStatus(String id, ApplicationDto.UpdateStatus data) {
        String companyId = securityUtils.getCurrentUser().getId();
        Application application = applicationRepository.findByIdAndCompanyId(id, companyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND));

        application.setApplicationStatus(data.getApplicationStatus());
        return applicationRepository.save(application);
    }

    public Optional<Application> findByCandidateIdAndJobId(String candidateId, String jobId) {
        return applicationRepository.findByCandidateIdAndJobId(candidateId, jobId);
    }

    public Long countByJobId(String jobId) {
        return applicationRepository.countByJobId(jobId);
    }
}
