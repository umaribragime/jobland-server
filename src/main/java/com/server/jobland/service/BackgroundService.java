package com.server.jobland.service;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.server.jobland.dto.BackgroundDto;
import com.server.jobland.entity.Background;
import com.server.jobland.lib.AppErrors;
import com.server.jobland.lib.AppUtils;
import com.server.jobland.repository.BackgroundRepository;
import com.server.jobland.security.SecurityUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BackgroundService {
    private final BackgroundRepository backgroundRepository;
    private final SecurityUtils securityUtils;

    public Background createBack(BackgroundDto.createBackground data) {
        try {
            Background back = new Background();
            String memberId = securityUtils.getCurrentUser().getId();

            back.setMemberId(memberId);
            back.setBackType(data.getBackType());
            back.setBackName(data.getBackName());
            back.setBackDesc(data.getBackDesc());
            back.setStarDate(data.getStarDate());
            back.setEndDate(data.getEndDate());
            return backgroundRepository.save(back);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, AppErrors.FAILED_TO_CREATE);
        }

    }

    public Background updateBack(String id, BackgroundDto.updateBackground data) {

        String memberId = securityUtils.getCurrentUser().getId();

        Background back = backgroundRepository.findByIdAndMemberId(id, memberId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND));

        AppUtils.copyNonNull(data, back);
        return backgroundRepository.save(back);

    }

    public List<Background> getMyBacks() {
        String memberId = securityUtils.getCurrentUser().getId();
        List<Background> result = backgroundRepository.findByMemberId(memberId);

        return result;
    }

    public List<Background> getMemberBacks(String memberId) {
        List<Background> result = backgroundRepository.findByMemberId(memberId);
        return result;
    }

    public Map<String, Boolean> deleteBack(String id) {
        String memberId = securityUtils.getCurrentUser().getId();

        Background back = backgroundRepository.findByIdAndMemberId(id, memberId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND));

        backgroundRepository.delete(back);
        return Map.of("success", true);
    }

}
