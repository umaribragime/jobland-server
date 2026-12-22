package com.server.jobland.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.server.jobland.dto.AdminDto;
import com.server.jobland.dto.MemberDto;
import com.server.jobland.entity.Background;
import com.server.jobland.entity.Member;
import com.server.jobland.lib.AppErrors;
import com.server.jobland.lib.AppUtils;
import com.server.jobland.lib.enums.MemberSort;
import com.server.jobland.lib.enums.MemberStatus;
import com.server.jobland.lib.enums.MemberType;
import com.server.jobland.lib.enums.ViewGroup;
import com.server.jobland.repository.MemberRepository;
import com.server.jobland.security.SecurityUtils;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;
    private final SecurityUtils securityUtils;
    private final ViewService viewService;
    private final BackgroundService backgroundService;

    public Member signup(MemberDto.Signup data) {
        if (data.getMemberType() == MemberType.ADMIN) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, AppErrors.ADMIN_SIGNUP_NOT_ALLOWED);
        }
        try {
            Member member = new Member();
            member.setMemberNick(data.getMemberNick().toLowerCase());
            member.setMemberPassword(
                    passwordEncoder.encode(data.getMemberPassword()));
            member.setMemberPhone(data.getMemberPhone());
            member.setMemberType(data.getMemberType());

            return memberRepository.save(member);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, AppErrors.NICK_OR_PHONE_USED);
        }

    }

    public Member login(MemberDto.Login data) {
        String nick = data.getMemberNick().toLowerCase();
        Member member = memberRepository.findByMemberNick(nick)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.LOGIN_FAILED));

        boolean isMatch = passwordEncoder.matches(data.getMemberPassword(), member.getMemberPassword());
        if (!isMatch) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, AppErrors.LOGIN_FAILED);
        }
        if (member.getMemberStatus() != MemberStatus.ACTIVE) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, AppErrors.INACTIVE_USER);
        }
        return member;
    }

    public Member checkMe() {
        String memberId = securityUtils.getCurrentUser().getId();

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.SOMETHING_WENT_WRONG));

        if (member.getMemberStatus() != MemberStatus.ACTIVE) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, AppErrors.INACTIVE_USER);
        }

        return member;
    }

    public Member getMember(String targetId) {
        Member targetMember = memberRepository.findById(targetId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND));

        if (targetMember.getMemberStatus() != MemberStatus.ACTIVE) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND);
        }

        if (securityUtils.isLoggedIn()) {
            String visitorId = securityUtils.getCurrentUser().getId();
            boolean existView = viewService.recordView(visitorId, targetId, ViewGroup.MEMBER);
            if (existView) {
                targetMember.setMemberViews(targetMember.getMemberViews() + 1);
            }
        }
        if (targetMember.getMemberType() == MemberType.CANDIDATE) {
            List<Background> backgrounds = backgroundService.getMemberBacks(targetId);
            targetMember.setMemberBackground(backgrounds);
        }
        return targetMember;
    }

    @Transactional
    public void updateMemberView(String memberId) {
        memberRepository.incrementMemberViews(memberId);
    }

    @Transactional
    public void updateActiveJobCounts(String memberId, int amount) {
        memberRepository.updateActiveJobCounts(memberId, amount);
    }

    public Map<String, Object> getMembers(MemberDto.MemberInquiry query) {
        Integer page = query.getPage();
        Integer limit = query.getLimit();

        MemberSort sortParams = query.getSort() != null ? query.getSort() : MemberSort.createdAt;
        Sort sort = MemberSort.memberViews.equals(sortParams) ? Sort.by(Sort.Direction.DESC, "memberViews")
                : Sort.by(Sort.Direction.DESC, "createdAt");

        PageRequest pageRequest = PageRequest.of(page - 1, limit, sort);

        Page<Member> memberList = memberRepository.findMembersByFilters(
                query.getMemberType(),
                query.getMemberCategory(),
                query.getMemberFeatured(),
                query.getSearch(),
                null,
                false,
                pageRequest);

        Map<String, Object> result = new HashMap<>();
        result.put("list", memberList.getContent());
        result.put("total", memberList.getTotalElements());
        result.put("pages", memberList.getTotalPages());

        return result;
    }

    public Member updateMember(MemberDto.UpdateMember data) {
        String memberId = securityUtils.getCurrentUser().getId();
        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND));

        if (member.getMemberStatus() != MemberStatus.ACTIVE) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, AppErrors.DATA_NOT_FOUND);
        }
        AppUtils.copyNonNull(data, member);
        return memberRepository.save(member);
    }

    /** ADMIN sevice **/
    public Map<String, Object> getMembersByAdmin(AdminDto.MembersInquiryByAdmin query) {
        Integer page = query.getPage();
        Integer limit = query.getLimit();

        MemberSort sortParams = query.getSort() != null ? query.getSort() : MemberSort.createdAt;
        Sort sort = MemberSort.memberViews.equals(sortParams) ? Sort.by(Sort.Direction.DESC, "memberViews")
                : Sort.by(Sort.Direction.DESC, "createdAt");

        PageRequest pageRequest = PageRequest.of(page - 1, limit, sort);

        Page<Member> memberList = memberRepository.findMembersByFilters(
                query.getMemberType(),
                query.getMemberCategory(),
                query.getMemberFeatured(),
                query.getSearch(),
                query.getMemberStatus(),
                true,
                pageRequest);

        Map<String, Object> result = new HashMap<>();
        result.put("list", memberList.getContent());
        result.put("total", memberList.getTotalElements());
        result.put("pages", memberList.getTotalPages());

        return result;
    }

    public Member updateMemberByAdmin(String id, AdminDto.MemberUpdateByAdmin data) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, AppErrors.DATA_NOT_FOUND));

        AppUtils.copyNonNull(data, member);

        return memberRepository.save(member);
    }

}
