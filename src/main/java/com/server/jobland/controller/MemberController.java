package com.server.jobland.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.server.jobland.dto.MemberDto;
import com.server.jobland.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/member")
public class MemberController {

    final private MemberService memberService;

    @PostMapping("/signup")
    public String signup(@RequestBody Object request) {
        System.out.println("Request: " + request);
        return memberService.signup();
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody MemberDto.Login request) {
        System.out.println("Request: " + request);
        return memberService.login();
    }
}
