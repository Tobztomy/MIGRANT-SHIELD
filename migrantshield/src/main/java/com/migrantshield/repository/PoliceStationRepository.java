package com.migrantshield.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.migrantshield.entity.PoliceStation;

public interface PoliceStationRepository extends JpaRepository<PoliceStation, Long> {
	PoliceStation findByUserId(Long userId);
}
