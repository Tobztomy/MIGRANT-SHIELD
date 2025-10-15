package com.migrantshield.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;

@Entity
public class MigrantCard {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long cardId;

	@ManyToOne
	@JoinColumn(name = "migrant_id")
	private Migrant migrant;

	private LocalDate cardAppliedDate;

	@ManyToOne
	@JoinColumn(name = "contractor_id")
	private Contractor contractor;

	private String cardStatus; // Pending, Approved, Rejected

	@Lob
	@Column(name = "pdf_file", columnDefinition = "LONGBLOB")
    private byte[] pdfFile;

	private LocalDateTime cardGeneratedAt;

	@ManyToOne
    @JoinColumn(name = "job_id") 
    private JobDetails job;
	
	// Getters and Setters
	public Long getCardId() {
		return cardId;
	}

	public void setCardId(Long cardId) {
		this.cardId = cardId;
	}

	public Migrant getMigrant() {
		return migrant;
	}

	public void setMigrant(Migrant migrant) {
		this.migrant = migrant;
	}

	public LocalDate getCardAppliedDate() {
		return cardAppliedDate;
	}

	public void setCardAppliedDate(LocalDate cardAppliedDate) {
		this.cardAppliedDate = cardAppliedDate;
	}

	public Contractor getContractor() {
		return contractor;
	}

	public void setContractor(Contractor contractor) {
		this.contractor = contractor;
	}

	public String getCardStatus() {
		return cardStatus;
	}

	public void setCardStatus(String cardStatus) {
		this.cardStatus = cardStatus;
	}



	public byte[] getPdfFile() {
		return pdfFile;
	}

	public void setPdfFile(byte[] pdfFile) {
		this.pdfFile = pdfFile;
	}

	public LocalDateTime getCardGeneratedAt() {
		return cardGeneratedAt;
	}

	public void setCardGeneratedAt(LocalDateTime cardGeneratedAt) {
		this.cardGeneratedAt = cardGeneratedAt;
	}

	public JobDetails getJob() {
		return job;
	}

	public void setJob(JobDetails job) {
		this.job = job;
	}

}
