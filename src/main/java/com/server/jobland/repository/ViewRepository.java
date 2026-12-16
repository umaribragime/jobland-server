package com.server.jobland.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.server.jobland.entity.View;

@Repository
public interface ViewRepository extends JpaRepository<View, String> {
    Optional<View> findFirstByMemberIdAndViewRefId(String memberId, String viewRefId);
}
