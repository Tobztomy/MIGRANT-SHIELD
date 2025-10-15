package com.migrantshield.service;

import java.util.List;

import com.migrantshield.entity.MigrantCard;

public interface MigrantCardService {

	List<MigrantCard> getCardsByStation(Long stationId);
	
	MigrantCard getCardById(Long cardId);   
    void saveCard(MigrantCard card);
    
    void rejectCard(Long cardId);
    void approveCard(Long cardId);
    
   List<MigrantCard> getAllMigrantCards();
   
   List<MigrantCard> getCardsByMigrantId(Long migrantId);
}
