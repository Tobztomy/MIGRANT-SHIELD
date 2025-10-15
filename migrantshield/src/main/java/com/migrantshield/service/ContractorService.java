package com.migrantshield.service;

import java.util.List;

import com.migrantshield.entity.Contractor;

public interface ContractorService {
	
    
    Contractor getContractorById(Long id);
    List<Contractor> getAllContractors();
    Contractor saveContractor(Contractor contractor);
    void deleteContractor(Long id);
    Contractor getContractorByUserId(Long userId);
    void updateContractor(Contractor contractor);
    

}
