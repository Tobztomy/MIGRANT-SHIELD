package com.migrantshield.service;

import java.util.List;

import com.migrantshield.entity.CrimeReport;

public interface CrimeReportService {
	void saveCrimeReport(CrimeReport crimeReport);
    List<CrimeReport> getAllCrimeReports();
    CrimeReport getCrimeReportById(Long id);
    void deleteCrimeReport(Long id);
    
}
