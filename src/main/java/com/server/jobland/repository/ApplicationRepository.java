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

        Optional<Application> findByIdAndCompanyId(String id, String companyId);

        @Query("SELECT a FROM Application a WHERE " +
                        "(:cadidateId IS NULL OR a.candidateId = :cadidateId) AND " +
                        "(:applicationStatus IS NULL OR a.applicationStatus = :applicationStatus)")
        Page<Application> findApplicationByFilters(
                        @Param("cadidateId") String cadidateId,
                        @Param("applicationStatus") ApplicationStatus applicationStatus,
                        Pageable pageable);

        @Query(value = "SELECT a FROM Application a " +
                        "JOIN FETCH a.candidate c " +
                        "JOIN FETCH a.job j " +
                        "WHERE a.companyId = :companyId " +
                        "AND (:jobId IS NULL OR a.jobId = :jobId ) " +
                        "AND (:status IS NULL OR a.applicationStatus = :status)", countQuery = "SELECT COUNT(a) FROM Application a "
                                        +
                                        "WHERE a.companyId = :companyId " +
                                        "AND (:jobId IS NULL OR a.jobId = :jobId) " +
                                        "AND (:status IS NULL OR a.applicationStatus = :status)")
        Page<Application> findCompanyApplications(
                        @Param("companyId") String companyId,
                        @Param("jobId") String jobId,
                        @Param("status") ApplicationStatus status,
                        Pageable pageable);

        long countByJobIdAndCompanyId(String jobId, String companyId);

        long countByJobIdAndCompanyIdAndApplicationStatus(
                        String jobId, String companyId, ApplicationStatus applicationStatus);

        Optional<Application> findByCandidateIdAndJobId(String candidateId, String jobId);

        long countByJobId(String jobId);

}
