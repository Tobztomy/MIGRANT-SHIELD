package com.migrantshield.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.migrantshield.entity.Migrant;
import com.migrantshield.repository.MigrantRepository;

@Service
public class MigrantServiceImpl implements MigrantService{

	@Autowired
    private MigrantRepository migrantRepository;

    @Override
    public Migrant getMigrantById(Long id) {
        return migrantRepository.findById(id).orElse(null);
    }

    @Override
    public List<Migrant> getAllMigrants() {
        return migrantRepository.findAll();
    }

    @Override
    public Migrant saveMigrant(Migrant migrant) {
        return migrantRepository.save(migrant);
    }

    @Override
    public void deleteMigrant(Long id) {
        migrantRepository.deleteById(id);
    }
    @Override
    public Migrant getMigrantByUserId(Long userId) {
        return migrantRepository.findByUserId(userId);
    }
   
    @Override
    public void updateMigrant(Migrant migrant) {
        migrantRepository.save(migrant);
    }
    
    @Override
    public List<Migrant> getMigrantsByStationId(Long stationId) {
        return migrantRepository.findByPoliceStation_Id(stationId);
    }
    
    
}
