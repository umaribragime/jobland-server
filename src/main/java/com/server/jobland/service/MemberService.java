package com.server.jobland.service;

import org.springframework.stereotype.Service;

@Service
public class MemberService {

    public String getMember() {
        return "Hello, this is a Member!";
    }

    public String login() {
        return "Member logged in!";
    }

}
