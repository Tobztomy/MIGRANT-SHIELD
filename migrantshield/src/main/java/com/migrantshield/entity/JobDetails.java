package com.migrantshield.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "job_details")
public class JobDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long jobId;

	private LocalDate jobStartDate;
	
	private LocalDate jobEndDate;

	private String jobDescription;

	private String jobLocation;

	private LocalDateTime jobCreatedAt = LocalDateTime.now();

	@ManyToOne
	@JoinColumn(name = "contractor_id") // FK column
	private Contractor contractor;

	@ManyToOne
	@JoinColumn(name = "migrant_id") // FK column
	private Migrant migrant;
	
	private String jobStatus; // Waiting, Accepted, Rejected

	private Long jobSalary;
	
	private String jobAction = "Not Requested";

	public JobDetails() {
		
	}

	public Long getJobId() {
		return jobId;
	}

	public void setJobId(Long jobId) {
		this.jobId = jobId;
	}

	public LocalDate getJobStartDate() {
		return jobStartDate;
	}

	public void setJobStartDate(LocalDate jobStartDate) {
		this.jobStartDate = jobStartDate;
	}

	public LocalDate getJobEndDate() {
		return jobEndDate;
	}

	public void setJobEndDate(LocalDate jobEndDate) {
		this.jobEndDate = jobEndDate;
	}

	public String getJobDescription() {
		return jobDescription;
	}

	public void setJobDescription(String jobDescription) {
		this.jobDescription = jobDescription;
	}

	public String getJobLocation() {
		return jobLocation;
	}

	public void setJobLocation(String jobLocation) {
		this.jobLocation = jobLocation;
	}

	public LocalDateTime getJobCreatedAt() {
		return jobCreatedAt;
	}

	public void setJobCreatedAt(LocalDateTime jobCreatedAt) {
		this.jobCreatedAt = jobCreatedAt;
	}

	public Contractor getContractor() {
		return contractor;
	}

	public void setContractor(Contractor contractor) {
		this.contractor = contractor;
	}

	public Migrant getMigrant() {
		return migrant;
	}

	public void setMigrant(Migrant migrant) {
		this.migrant = migrant;
	}

	public String getJobStatus() {
		return jobStatus;
	}

	public void setJobStatus(String jobStatus) {
		this.jobStatus = jobStatus;
	}

	public Long getJobSalary() {
		return jobSalary;
	}

	public void setJobSalary(Long jobSalary) {
		this.jobSalary = jobSalary;
	}

	public String getJobAction() {
		return jobAction;
	}

	public void setJobAction(String jobAction) {
		this.jobAction = jobAction;
	}

}
