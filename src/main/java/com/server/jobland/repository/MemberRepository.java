package com.server.jobland.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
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

    @Query("SELECT m FROM Member.m WHERE " +
            "(:isAdmin = true OR (m.memberStatus = com.server.jobland.lib.enums.MemberStatus.ACTIVE AND m.memberType != com.server.jobland.lib.enum.MemberType.ADMIN))"
            +
            "AND (:memberType IS NULL OR m.memberType = :memberType) " +
            "AND (:memberCategory IS NULL OR m.memberCategory = :memberCategory) " +
            "AND (:search IS NULL OR LOWER(m.memberNick) LIKE LOWER(CONCAT('%', :search, '%'))) " +
            "AND (:member IS NULL OR m.memberCategory = :memberCategory) " +
            "AND (:memberCategory IS NULL OR m.memberCategory = :memberCategory) ")
    Page<Member> findMembersByFilters(

    );
}
