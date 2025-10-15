package com.migrantshield.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.migrantshield.entity.Contractor;

public interface ContractorRepository extends JpaRepository<Contractor, Long>{
	Contractor findByUserId(Long userId);
}
