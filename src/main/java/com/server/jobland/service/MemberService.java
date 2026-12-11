package com.server.jobland.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.server.jobland.dto.MemberDto;
import com.server.jobland.entity.Member;
import com.server.jobland.lib.AppErrors;
import com.server.jobland.lib.enums.MemberType;
import com.server.jobland.repository.MemberRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final PasswordEncoder passwordEncoder;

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

    public String login() {
        return "Member logged in!";
    }

}
