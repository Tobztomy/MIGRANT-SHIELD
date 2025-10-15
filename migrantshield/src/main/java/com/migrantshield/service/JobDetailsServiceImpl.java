package com.migrantshield.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.migrantshield.entity.JobDetails;
import com.migrantshield.entity.MigrantCard;
import com.migrantshield.repository.JobDetailsRepository;
import com.migrantshield.repository.MigrantCardRepository;

@Service
public class JobDetailsServiceImpl implements JobDetailsService{
	@Autowired
    private JobDetailsRepository jobDetailsRepository;
	
	@Autowired
    private MigrantCardRepository migrantCardRepository;

    @Override
    public JobDetails addJob(JobDetails job) {
        // Set default status to "Waiting" for new jobs
        job.setJobStatus("Waiting");
        return jobDetailsRepository.save(job);
    }

    @Override
    public List<JobDetails> getAcceptedJobs() {
        return jobDetailsRepository.findByJobStatus("Requested");
    }

    @Override
    public List<JobDetails> getAllJobs() {
        return jobDetailsRepository.findAll();
    }
    @Override
    public List<JobDetails> getJobsByContractorId(Long contractorId) {
        return jobDetailsRepository.findByContractorId(contractorId);
    }
    
    
    @Override
    public JobDetails getJobById(Long jobId) {
        return jobDetailsRepository.findById(jobId).orElse(null);
    }
    @Override
    public JobDetails updateJob(JobDetails job) {
        return jobDetailsRepository.save(job);   
    }
    @Override
    public List<JobDetails> getRequestedJobsByContractor(Long contractorId) {
        return jobDetailsRepository.findByContractorIdAndMigrantIsNotNull(contractorId);
    }
    
    @Override
    public void requestJobCard(Long jobId) {
        JobDetails job = jobDetailsRepository.findById(jobId).orElseThrow();

        // Update jobAction
        job.setJobAction("Job Card Requested");
        jobDetailsRepository.save(job);

        // Insert into migrant_card
        MigrantCard card = new MigrantCard();
        card.setMigrant(job.getMigrant());
        card.setContractor(job.getContractor());
        card.setJob(job);
        card.setCardAppliedDate(LocalDate.now());

        migrantCardRepository.save(card);
    }
    @Override
    public List<JobDetails> getAcceptedMigrantJobs() {
        return jobDetailsRepository.findByJobStatus("Requested");
    }
   
}
