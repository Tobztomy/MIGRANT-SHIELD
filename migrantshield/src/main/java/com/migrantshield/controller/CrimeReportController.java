package com.migrantshield.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.migrantshield.entity.CrimeReport;
import com.migrantshield.entity.Migrant;
import com.migrantshield.service.CrimeReportService;
import com.migrantshield.service.MigrantService;

@Controller
public class CrimeReportController {
	@Autowired
	 private MigrantService migrantService;
	@Autowired
	 private  CrimeReportService crimeReportService;
	
	 // Show add crime form
    @GetMapping("/crime/add")
    public ModelAndView showAddCrimeForm() {
        ModelAndView mav = new ModelAndView("addCrimeReport");
        List<Migrant> migrants = migrantService.getAllMigrants();
        mav.addObject("migrantList", migrants);
        mav.addObject("crimeReport", new CrimeReport());
        return mav;
    }

    // Save crime report
    @PostMapping("/crime/save")
    public ModelAndView saveCrimeReport(CrimeReport crimeReport) {
    	Long migrantId = crimeReport.getMigrant().getId();
        Migrant persistentMigrant = migrantService.getMigrantById(migrantId);

        crimeReport.setMigrant(persistentMigrant);  // replace transient with managed entity
        crimeReport.setCrimeReportedAt(LocalDateTime.now());
        persistentMigrant.setStatus("blacklisted");

        crimeReportService.saveCrimeReport(crimeReport);

        ModelAndView mav = new ModelAndView("addCrimeReport");
        mav.addObject("migrantList", migrantService.getAllMigrants());
        mav.addObject("crimeReport", new CrimeReport());
        mav.addObject("successMessage", "Crime report saved successfully!");
        return mav;
    }
    
    @GetMapping("/crime/view")
    public ModelAndView viewCrimeReports() {
        ModelAndView mav = new ModelAndView("viewCrimeReports");

        // Fetch all crime reports
        List<CrimeReport> crimeReports = crimeReportService.getAllCrimeReports();

        mav.addObject("crimeReports", crimeReports);
        return mav;
    }
    
    @GetMapping("admin/crime/view")
    public ModelAndView viewAdminCrimeReports() {
        ModelAndView mav = new ModelAndView("viewAdminCrimeReports");

        // Fetch all crime reports
        List<CrimeReport> crimeReports = crimeReportService.getAllCrimeReports();

        mav.addObject("crimeReports", crimeReports);
        return mav;
    }
}
