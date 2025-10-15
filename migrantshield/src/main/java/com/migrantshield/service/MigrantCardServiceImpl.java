package com.migrantshield.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.migrantshield.entity.MigrantCard;
import com.migrantshield.repository.MigrantCardRepository;

@Service
public class MigrantCardServiceImpl implements MigrantCardService{
	  @Autowired
	    private MigrantCardRepository migrantCardRepository;

	    public List<MigrantCard> getCardsByStation(Long stationId) {
	        return migrantCardRepository.findByMigrant_PoliceStation_Id(stationId);
	    }


	    @Override
	    public MigrantCard getCardById(Long cardId) {
	        return migrantCardRepository.findById(cardId).orElse(null);
	    }
	    

	    @Override
	    public void saveCard(MigrantCard card) {
	        migrantCardRepository.save(card);
	    }
	    
	    @Override
	    public void approveCard(Long cardId) {
	        MigrantCard card = migrantCardRepository.findById(cardId).orElseThrow();
	        card.setCardStatus("Approved");
	        migrantCardRepository.save(card);
	    }
	    
	    @Override
	    public void rejectCard(Long cardId) {
	        MigrantCard card = migrantCardRepository.findById(cardId).orElseThrow();
	        card.setCardStatus("Rejected");
	        migrantCardRepository.save(card);
	    }
	    
	    @Override
	    public List<MigrantCard> getAllMigrantCards() {
	        return migrantCardRepository.findAll();
	    }
	    
	    @Override
	    public List<MigrantCard> getCardsByMigrantId(Long migrantId) {
	        return migrantCardRepository.findByMigrantId(migrantId);
	    }
	   
}
