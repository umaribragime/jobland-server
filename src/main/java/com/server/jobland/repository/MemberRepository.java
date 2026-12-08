package com.server.jobland.repository;

import org.springframework.stereotype.Repository;

import com.server.jobland.entity.Member;

@Repository
public interface MemberRepository {
    Member findById(String id);

    Member findByMemberEmail(String memberEmail);

    Member findByMemberPhone(String memberPhone);
}
