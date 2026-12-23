package com.server.jobland.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.server.jobland.entity.Application;
import com.server.jobland.lib.enums.ApplicationStatus;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, String> {
    Boolean existsByJobIdAndCandidateId(String jobId, String candidateId);

    Optional<Application> findByIdAndCandidateId(String id, String candidateId);

    @Query("SELECT a FROM Application a WHERE " +
            "(:cadidateId IS NULL OR a.candidateId = :cadidateId) AND " +
            "(:applicationStatus IS NULL OR a.applicationStatus = :applicationStatus)")
    Page<Application> findApplicationByFilters(
            @Param("cadidateId") String cadidateId,
            @Param("applicationStatus") ApplicationStatus applicationStatus,
            Pageable pageable);
}
