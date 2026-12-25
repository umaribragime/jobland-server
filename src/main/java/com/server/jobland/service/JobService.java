package com.server.jobland.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.server.jobland.dto.AdminDto;
import com.server.jobland.dto.CompanyDto;
import com.server.jobland.dto.JobDto;
import com.server.jobland.entity.Job;
import com.server.jobland.lib.AppErrors;
import com.server.jobland.lib.AppUtils;
import com.server.jobland.lib.enums.JobSort;
import com.server.jobland.lib.enums.JobStatus;
import com.server.jobland.lib.enums.ViewGroup;
import com.server.jobland.repository.JobRepository;
import com.server.jobland.security.SecurityUtils;

import jakarta.transaction.Transactional;

@Service
public class JobService {
    private final JobRepository jobRepository;
    private final SecurityUtils securityUtils;
    private final MemberService memberService;
    private final ViewService viewService;
    private final ApplicationService applicationService;

    public JobService(JobRepository jobRepository, SecurityUtils securityUtils, MemberService memberService,
            ViewService viewService, @Lazy ApplicationService applicationService) {
        this.jobRepository = jobRepository;
        this.securityUtils = securityUtils;
        this.memberService = memberService;
        this.viewService = viewService;
        this.applicationService = applicationService;
    }

    public Map<String, Object> getJobs(JobDto.JobInquiry query) {
        Integer page = query.getPage();
        Integer limit = query.getLimit();

        JobSort sortParams = query.getJobSort() != null ? query.getJobSort() : JobSort.createdAt;
        Sort sort = JobSort.jobViews.equals(sortParams) ? Sort.by(Sort.Direction.DESC, "jobViews")
                : Sort.by(Sort.Direction.DESC, "createdAt");

        PageRequest pageRequest = PageRequest.of(page - 1, limit, sort);
        Page<Job> jobList = jobRepository.findJobsByFilters(
                "PUBLIC",
                null,
                query.getJobType(),
                query.getJobCategory(),
                query.getJobLevel(),
                query.getJobCountry(),
                null,
                query.getCompanyId(),
                query.getSearch(),
                pageRequest);

        Map<String, Object> result = new HashMap<>();
        result.put("list", jobList.getContent());
        result.put("total", jobList.getTotalElements());
        result.put("pages", jobList.getTotalPages());
        return result;
    }

    @Transactional
    public Job getJob(String targetId) {
        Job targetJob = jobRepository.findById(targetId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND));
        if (targetJob.getJobStatus() != JobStatus.ACTIVE) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND);
        }

        if (securityUtils.isLoggedIn()) {
            String visitorId = securityUtils.getCurrentUser().getId();
            boolean existViews = viewService.recordView(visitorId, targetId, ViewGroup.JOB);
            if (existViews) {
                targetJob.setJobViews(targetJob.getJobViews() + 1);
            }

            applicationService.findByCandidateIdAndJobId(visitorId, targetId).ifPresent(app -> {
                targetJob.setMeApplied(app);
            });
        }
        return targetJob;
    }

    @Transactional
    public void updateJobView(String jobId) {
        jobRepository.incrementJobViews(jobId);
    }

    /** COMPANY service **/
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

    @Transactional
    public Job updateJob(String id, CompanyDto.UpdateJob data) {
        String companyId = securityUtils.getCurrentUser().getId();
        Job job = jobRepository.findByIdAndCompanyId(id, companyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND));

        JobStatus oldStatus = job.getJobStatus();
        AppUtils.copyNonNull(data, job);
        JobStatus newStatus = job.getJobStatus();

        if (oldStatus != newStatus) {
            if (oldStatus == JobStatus.ACTIVE) {
                memberService.updateActiveJobCounts(companyId, -1);
            } else if (newStatus == JobStatus.ACTIVE) {
                memberService.updateActiveJobCounts(companyId, 1);
            }
        }
        return jobRepository.save(job);
    }

    public Map<String, Object> getCompanyJobs(CompanyDto.CompanyJobsInquiry query) {
        Integer page = query.getPage();
        Integer limit = query.getLimit();
        String companyId = securityUtils.getCurrentUser().getId();

        JobSort sortParams = query.getJobSort() != null ? query.getJobSort() : JobSort.createdAt;
        Sort sort = JobSort.jobViews.equals(sortParams) ? Sort.by(Sort.Direction.DESC, "jobViews")
                : Sort.by(Sort.Direction.DESC, "createdAt");

        PageRequest pageRequest = PageRequest.of(page - 1, limit, sort);

        Page<Job> jobList = jobRepository.findJobsByFilters(
                "COMPANY",
                companyId,
                query.getJobType(),
                query.getJobCategory(),
                query.getJobLevel(),
                query.getJobCountry(),
                query.getJobStatus(),
                null,
                query.getSearch(),
                pageRequest);

        jobList.getContent().forEach(item -> {
            item.setAppliedCount(applicationService.countByJobId(item.getId()));
        });

        Map<String, Object> result = new HashMap<>();
        result.put("list", jobList.getContent());
        result.put("total", jobList.getTotalElements());
        result.put("pages", jobList.getTotalPages());
        return result;
    }

    public Job getCompanyJob(String id) {
        String companyId = securityUtils.getCurrentUser().getId();
        Job targetJob = jobRepository.findByIdAndCompanyId(id, companyId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND));

        return targetJob;
    }

    // ** ADMIN **//
    public Map<String, Object> getJobsByAdmin(AdminDto.JobsInquiryByAdmin query) {
        Integer page = query.getPage();
        Integer limit = query.getLimit();

        JobSort sortParams = query.getJobSort() != null ? query.getJobSort() : JobSort.createdAt;
        Sort sort = JobSort.jobViews.equals(sortParams) ? Sort.by(Sort.Direction.DESC, "jobViews")
                : Sort.by(Sort.Direction.DESC, "createdAt");

        PageRequest pageRequest = PageRequest.of(page - 1, limit, sort);

        Page<Job> jobList = jobRepository.findJobsByFilters(
                "ADMIN",
                null,
                query.getJobType(),
                query.getJobCategory(),
                query.getJobLevel(),
                query.getJobCountry(),
                query.getJobStatus(),
                query.getCompanyId(),
                query.getSearch(),
                pageRequest);

        jobList.getContent().forEach(item -> {
            item.setAppliedCount(applicationService.countByJobId(item.getId()));
        });

        Map<String, Object> result = new HashMap<>();
        result.put("list", jobList.getContent());
        result.put("total", jobList.getTotalElements());
        result.put("pages", jobList.getTotalPages());

        return result;
    }

    public Job updateJobByAdmin(String id, AdminDto.JobUpdateByAdmin data) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND));

        JobStatus oldStatus = job.getJobStatus();
        AppUtils.copyNonNull(data, job);
        JobStatus newStatus = job.getJobStatus();

        if (oldStatus != newStatus) {
            if (oldStatus == JobStatus.ACTIVE) {
                memberService.updateActiveJobCounts(job.getCompanyId(), -1);
            } else if (newStatus == JobStatus.ACTIVE) {
                memberService.updateActiveJobCounts(job.getCompanyId(), 1);
            }
        }
        return jobRepository.save(job);
    }

}
