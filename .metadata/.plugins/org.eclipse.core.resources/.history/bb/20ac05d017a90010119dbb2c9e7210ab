package com.migrantshield.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.migrantshield.entity.JobDetails;

@Repository
public interface JobDetailsRepository extends JpaRepository<JobDetails, Long>{
	List<JobDetails> findByJobStatus(String jobStatus);
	List<JobDetails> findByContractorId(Long contractorId);
	
	List<JobDetails> findByContractorIdAndMigrantIsNotNull(Long contractorId);
}
