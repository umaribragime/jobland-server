package com.server.jobland.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.server.jobland.dto.AdminDto;
import com.server.jobland.entity.Job;
import com.server.jobland.entity.Member;
import com.server.jobland.service.JobService;
import com.server.jobland.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final MemberService memberService;
    private final JobService jobService;

    @GetMapping("/member/list")
    public ResponseEntity<Object> getMembersByAdmin(@Valid AdminDto.MembersInquiryByAdmin body) {
        Map<String, Object> result = memberService.getMembersByAdmin(body);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/member/update/{id}")
    public Object updateMemberByAdmin(@PathVariable("id") String id,
            @Valid @RequestBody AdminDto.MemberUpdateByAdmin body) {
        Member result = memberService.updateMemberByAdmin(id, body);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/job/list")
    public ResponseEntity<Object> getJobsByAdmin(@Valid AdminDto.JobsInquiryByAdmin body) {
        Map<String, Object> result = jobService.getJobsByAdmin(body);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/job/update/{id}")
    public ResponseEntity<Job> updateJobByAdmin(
            @Valid AdminDto.JobUpdateByAdmin body,
            @PathVariable("id") String id) {
        Job result = jobService.updateJobByAdmin(id, body);
        return ResponseEntity.ok(result);
    }
}
