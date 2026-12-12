package com.server.jobland.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.server.jobland.dto.MemberDto;
import com.server.jobland.entity.Member;
import com.server.jobland.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/member")
public class MemberController {

    final private MemberService memberService;

    @PostMapping("/signup")
    public ResponseEntity<Object> signup(@Valid @RequestBody MemberDto.Signup body) {
        Member member = memberService.signup(body);

        // TODO: token authentication

        Map<String, Object> result = Map.of("Member", member);
        return ResponseEntity.status(HttpStatus.CREATED).body(result);
    }

    @PostMapping("/login")
    public ResponseEntity<Object> login(@Valid @RequestBody MemberDto.Login body) {
        Member member = memberService.login(body);

        // TODO: token authentication

        Map<String, Object> result = Map.of("Member", member);

        return ResponseEntity.ok().body(result);

    }
}
