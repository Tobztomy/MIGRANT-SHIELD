package com.migrantshield.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.migrantshield.entity.Migrant;

public interface MigrantRepository extends JpaRepository<Migrant, Long>{
	Migrant findByUserId(Long userId);
	List<Migrant> findByPoliceStation_Id(Long stationId);
}
