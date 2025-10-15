package com.migrantshield.service;

import java.util.List;

import com.migrantshield.entity.Migrant;

public interface MigrantService {
	Migrant getMigrantById(Long id);

    List<Migrant> getAllMigrants();

    Migrant saveMigrant(Migrant migrant);

    void deleteMigrant(Long id);
    
    Migrant getMigrantByUserId(Long userId);
    
    void updateMigrant(Migrant migrant);
    List<Migrant> getMigrantsByStationId(Long stationId);
    
}
