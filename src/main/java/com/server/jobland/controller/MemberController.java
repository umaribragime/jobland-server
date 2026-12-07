package com.server.jobland.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.server.jobland.service.MemberService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class MemberController {

    final private MemberService memberService;

    @GetMapping("/member")
    public String getMember() {
        return memberService.getMember();
    }

    @PostMapping("/member/login")
    public String login(@RequestBody Object request) {
        System.out.println("Request: " + request);
        return memberService.login();
    }
}
