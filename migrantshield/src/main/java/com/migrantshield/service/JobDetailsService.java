package com.migrantshield.service;

import java.util.List;

import com.migrantshield.entity.JobDetails;


public interface JobDetailsService {
	 // Contractor adds a new job
    JobDetails addJob(JobDetails job);

    // Get all jobs with status "Accepted" (for migrants)
    List<JobDetails> getAcceptedJobs();

    // Get all jobs (for contractors)
    List<JobDetails> getAllJobs();
    
    List<JobDetails> getJobsByContractorId(Long contractorId);
    JobDetails getJobById(Long jobId);

    JobDetails updateJob(JobDetails job);
    
    List<JobDetails> getRequestedJobsByContractor(Long contractorId);
    
    void requestJobCard(Long jobId);
    List<JobDetails> getAcceptedMigrantJobs();
    
    
    


    
}
