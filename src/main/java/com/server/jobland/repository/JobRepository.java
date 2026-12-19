package com.server.jobland.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.server.jobland.entity.Job;

@Repository
public interface JobRepository extends JpaRepository<Job, String> {

}
