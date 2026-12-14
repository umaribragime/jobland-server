package com.server.jobland.security;

import com.server.jobland.lib.enums.MemberType;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JoblandPrincipal {
    private String id;
    private String memberNick;
    private MemberType memberType;
}
