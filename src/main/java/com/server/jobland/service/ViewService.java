package com.server.jobland.service;

import java.util.Optional;

import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import com.server.jobland.entity.View;
import com.server.jobland.lib.enums.ViewGroup;
import com.server.jobland.repository.ViewRepository;

import jakarta.transaction.Transactional;

@Service
public class ViewService {
    private final ViewRepository viewRepository;
    private final MemberService memberService;
    private final JobService jobService;

    public ViewService(ViewRepository viewRepository, @Lazy MemberService memberService, @Lazy JobService jobService) {
        this.viewRepository = viewRepository;
        this.memberService = memberService;
        this.jobService = jobService;
    }

    @Transactional
    public boolean recordView(String memberId, String viewRefId, ViewGroup viewGroup) {
        Optional<View> existVeiew = viewRepository.findFirstByMemberIdAndViewRefId(memberId, viewRefId);
        if (!existVeiew.isPresent()) {
            View newView = new View();
            newView.setMemberId(memberId);
            newView.setViewRefId(viewRefId);
            newView.setViewGroup(viewGroup);
            viewRepository.save(newView);

            switch (viewGroup) {
                case ViewGroup.MEMBER:
                    memberService.updateMemberView(viewRefId);
                    break;
                case ViewGroup.JOB:
                    jobService.updateJobView(viewRefId);
                    break;

                default:
                    break;
            }
            return true;
        }
        return false;

    }
}
