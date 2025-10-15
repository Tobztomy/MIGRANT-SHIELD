package com.migrantshield.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.migrantshield.entity.Contractor;
import com.migrantshield.repository.ContractorRepository;

@Service
public class ContractorServiceImpl implements ContractorService {

	@Autowired
    private ContractorRepository contractorRepository;

    @Override
    public Contractor getContractorById(Long id) {
        return contractorRepository.findById(id).orElse(null);
    }

    @Override
    public List<Contractor> getAllContractors() {
        return contractorRepository.findAll();
    }

    @Override
    public Contractor saveContractor(Contractor contractor) {
        return contractorRepository.save(contractor);
    }

    @Override
    public void deleteContractor(Long id) {
        contractorRepository.deleteById(id);
    }

    @Override
    public Contractor getContractorByUserId(Long userId) {
        return contractorRepository.findByUserId(userId);
    }

    @Override
    public void updateContractor(Contractor contractor) {
        contractorRepository.save(contractor);
    }

}
