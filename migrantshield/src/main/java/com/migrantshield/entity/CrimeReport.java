package com.migrantshield.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "crime_report")
public class CrimeReport {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "crime_id")
    private Long crimeId;

    @Column(name = "crime_type")
    private String crimeType;

    @Column(name = "crime_description", columnDefinition = "TEXT")
    private String crimeDescription;

    @Column(name = "crime_date_reported")
    private LocalDate crimeDateReported;

    @Column(name = "crime_status")
    private String crimeStatus; // Pending, Investigating, Closed

    @Column(name = "crime_reported_by")
    private String crimeReportedBy;

    @Column(name = "crime_reported_at")
    private LocalDateTime crimeReportedAt;

    @Column(name = "crime_fir_number")
    private String crimeFIRNumber;

    @ManyToOne
    @JoinColumn(name = "migrant_id")
    private Migrant migrant;

    public CrimeReport() {
		
	}
    // Getters and Setters

    public Long getCrimeId() {
        return crimeId;
    }

    public void setCrimeId(Long crimeId) {
        this.crimeId = crimeId;
    }

    public String getCrimeType() {
        return crimeType;
    }

    public void setCrimeType(String crimeType) {
        this.crimeType = crimeType;
    }

    public String getCrimeDescription() {
        return crimeDescription;
    }

    public void setCrimeDescription(String crimeDescription) {
        this.crimeDescription = crimeDescription;
    }

    public LocalDate getCrimeDateReported() {
        return crimeDateReported;
    }

    public void setCrimeDateReported(LocalDate crimeDateReported) {
        this.crimeDateReported = crimeDateReported;
    }

    public String getCrimeStatus() {
        return crimeStatus;
    }

    public void setCrimeStatus(String crimeStatus) {
        this.crimeStatus = crimeStatus;
    }

    public String getCrimeReportedBy() {
        return crimeReportedBy;
    }

    public void setCrimeReportedBy(String crimeReportedBy) {
        this.crimeReportedBy = crimeReportedBy;
    }

    public LocalDateTime getCrimeReportedAt() {
        return crimeReportedAt;
    }

    public void setCrimeReportedAt(LocalDateTime crimeReportedAt) {
        this.crimeReportedAt = crimeReportedAt;
    }

    public Migrant getMigrant() {
        return migrant;
    }

    public void setMigrant(Migrant migrant) {
        this.migrant = migrant;
    }

    public String getCrimeFIRNumber() {
        return crimeFIRNumber;
    }

    public void setCrimeFIRNumber(String crimeFIRNumber) {
        this.crimeFIRNumber = crimeFIRNumber;
    }

}
