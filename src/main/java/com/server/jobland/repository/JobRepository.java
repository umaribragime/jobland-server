package com.server.jobland.repository;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.server.jobland.entity.Job;
import com.server.jobland.lib.enums.CategoryType;
import com.server.jobland.lib.enums.Country;
import com.server.jobland.lib.enums.JobLevel;
import com.server.jobland.lib.enums.JobStatus;
import com.server.jobland.lib.enums.JobType;

@Repository
public interface JobRepository extends JpaRepository<Job, String> {
        Optional<Job> findByIdAndCompanyId(String id, String companyId);

        @Modifying
        @Query("UPDATE Job j SET j.jobViews = j.jobViews + 1 WHERE j.id = :jobId")
        void incrementJobViews(@Param("jobId") String id);

        @Query("SELECT j FROM Job j WHERE " +
                        "( " +
                        "(:mode = 'ADMIN') OR " +
                        "(:mode = 'COMPANY' AND j.jobStatus != com.server.jobland.lib.enums.JobStatus.DELETED AND j.companyId = :currentCompanyId) OR "
                        +
                        "(:mode = 'PUBLIC' AND j.jobStatus = com.server.jobland.lib.enums.JobStatus.ACTIVE)) " +
                        "AND (:jobType IS NULL OR j.jobType = :jobType) " +
                        "AND (:jobCategory IS NULL OR j.jobCategory = :jobCategory) " +
                        "AND (:jobLevel IS NULL OR j.jobLevel = :jobLevel) " +
                        "AND (:jobCountry IS NULL OR j.jobCountry = :jobCountry) " +
                        "AND (:jobStatus IS NULL OR j.jobStatus = :jobStatus) " +
                        "AND (:targetCompanyId IS NULL OR j.companyId = :targetCompanyId) " +
                        "AND (:search IS NULL OR LOWER(j.jobTitle) LIKE LOWER(CONCAT('%', :search, '%'))) ")
        Page<Job> findJobsByFilters(
                        @Param("mode") String mode,
                        @Param("currentCompanyId") String currentCompanyId,
                        @Param("jobType") JobType jobType,
                        @Param("jobCategory") CategoryType jobCategory,
                        @Param("jobLevel") JobLevel jobLevel,
                        @Param("jobCountry") Country jobCountry,
                        @Param("jobStatus") JobStatus jobStatus,
                        @Param("targetCompanyId") String targetCompanyId,
                        @Param("search") String search,
                        Pageable pageable);
}
