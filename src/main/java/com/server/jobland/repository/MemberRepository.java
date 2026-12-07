package com.server.jobland.repository;

import com.server.jobland.entity.Member;

public interface MemberRepository {
    Member findById(String id);

    Member findByMemberEmail(String memberEmail);

    Member findByMemberPhone(String memberPhone);
}
