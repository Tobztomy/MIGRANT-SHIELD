package com.migrantshield.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.migrantshield.entity.CrimeReport;

@Repository
public interface CrimeReportRepository extends JpaRepository<CrimeReport, Long>{

}
