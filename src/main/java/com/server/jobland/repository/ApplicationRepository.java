package com.server.jobland.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.server.jobland.entity.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, String> {
    Boolean existsByJobIdAndCandidateId(String jobId, String candidateId);

    Optional<Application> findByIdAndCandidateId(String id, String candidateId);
}
