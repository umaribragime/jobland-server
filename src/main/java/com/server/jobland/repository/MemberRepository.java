package com.server.jobland.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.server.jobland.entity.Member;

@Repository
public interface MemberRepository extends JpaRepository<Member, String> {
    Optional<Member> findByMemberNick(String memberNick);

    @Modifying
    @Query("UPDATE Member m SET m.memberViews = m.memberViews + 1 WHERE m.id = :memberId")
    void incrementMemberViews(@Param("memberId") String id);
}
