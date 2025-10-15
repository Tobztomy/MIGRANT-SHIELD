package com.migrantshield.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.migrantshield.entity.MigrantCard;

public interface MigrantCardRepository extends JpaRepository<MigrantCard, Long> {
	List<MigrantCard> findByCardStatus(String status);
	
	
	List<MigrantCard> findByMigrant_PoliceStation_Id(Long stationId);
	
	List<MigrantCard> findByMigrantId(Long migrantId);

}
