package com.migrantshield.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.migrantshield.entity.CrimeReport;
import com.migrantshield.repository.CrimeReportRepository;

@Service
public class CrimeReportServiceImpl implements CrimeReportService{
	@Autowired
	private  CrimeReportRepository crimeReportRepository;
	
    @Override
    public void saveCrimeReport(CrimeReport crimeReport) {
        crimeReportRepository.save(crimeReport);
    }

    @Override
    public List<CrimeReport> getAllCrimeReports() {
        return crimeReportRepository.findAll();
    }

    @Override
    public CrimeReport getCrimeReportById(Long id) {
        return crimeReportRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteCrimeReport(Long id) {
        crimeReportRepository.deleteById(id);
    }
}
