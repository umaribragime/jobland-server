package com.server.jobland.service;

import org.springframework.stereotype.Service;

@Service
public class MemberService {

    public String signup() {
        return "Member signed up!";
    }

    public String login() {
        return "Member logged in!";
    }

}
