package com.migrantshield.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

import com.migrantshield.entity.Migrant;
import com.migrantshield.entity.MigrantCard;
import com.migrantshield.service.MigrantCardService;
import com.migrantshield.service.MigrantService;


@Controller
public class StationController {
	

	@Autowired
    private MigrantService migrantService;
	@Autowired
    private MigrantCardService migrantCardService;

    @GetMapping("/migrantCardsByStation")
    public ModelAndView viewCards(Long stationId) {
        ModelAndView mv = new ModelAndView("stationCards"); // JSP name

        List<Migrant> migrants = migrantService.getMigrantsByStationId(stationId);
        List<MigrantCard> cards = migrantCardService.getCardsByStation(stationId);
        mv.addObject("migrantCards", cards);
        mv.addObject("stationId", stationId);
        return mv;
    }

}
