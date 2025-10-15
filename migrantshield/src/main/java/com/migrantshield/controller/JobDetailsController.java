package com.migrantshield.controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.migrantshield.entity.Contractor;
import com.migrantshield.entity.JobDetails;
import com.migrantshield.entity.MigrantCard;
import com.migrantshield.service.ContractorService;
import com.migrantshield.service.JobDetailsService;
import com.migrantshield.service.MigrantCardService;
import com.migrantshield.service.MigrantService;
import com.migrantshield.service.StationService;

import jakarta.servlet.http.HttpSession;

@Controller
public class JobDetailsController {
	@Autowired
    private JobDetailsService jobDetailsService;

    @Autowired
    private ContractorService contractorService;
    
    @Autowired
    private MigrantService migrantService;
    @Autowired
    private MigrantCardService migrantCardService;
    
    @Autowired
    private StationService stationService;
    
    @Autowired
    private JobDetailsService jobService;

    
    @GetMapping("/job/add")
    public ModelAndView showAddJobForm(HttpSession session) {
        ModelAndView mav = new ModelAndView("addJob");
        mav.addObject("job", new JobDetails());

        // Get contractor info from session
        Long contractorId = (Long) session.getAttribute("contractorId");
        if (contractorId != null) {
            Contractor contractor = contractorService.getContractorById(contractorId);
            mav.addObject("contractor", contractor);
        }

        return mav;
    }

    
    @PostMapping("/job/add")
    public ModelAndView addJob(@ModelAttribute("job") JobDetails job, HttpSession session) {

        Long contractorId = (Long) session.getAttribute("contractorId");

        if (contractorId != null) {
            Contractor contractor = contractorService.getContractorById(contractorId);
            job.setContractor(contractor);
        }

        job.setJobStatus("Waiting");
        jobDetailsService.addJob(job);

        
        return new ModelAndView("redirect:/job/list/contractor/" + contractorId);
    }

    
    @GetMapping("/job/list/contractor/{contractorId}")
    public ModelAndView viewJobsByContractor(@PathVariable Long contractorId) {
        List<JobDetails> jobList = jobDetailsService.getJobsByContractorId(contractorId);
        ModelAndView mav = new ModelAndView("jobList");
        mav.addObject("jobs", jobList);
        mav.addObject("contractorId", contractorId); 
        return mav;
    }
    
    // Show all jobs
    @GetMapping("/job/migrant/list")
    public ModelAndView viewAllJobs() {
        List<JobDetails> allJobs = jobDetailsService.getAllJobs();
        ModelAndView mav = new ModelAndView("migrantJobList");
        mav.addObject("jobs", allJobs);
        return mav;
    }

   

    // Show accepted jobs for migrants
    @GetMapping("/job/accepted")
    public ModelAndView viewAcceptedJobs(HttpSession session) {
    	
    	Long migrantId = (Long) session.getAttribute("migrantId");
        if (migrantId == null) {
            return new ModelAndView("redirect:/login");
        }
        List<JobDetails> acceptedJobs = jobDetailsService.getAcceptedJobs();
        
        List<MigrantCard> migrantCards = migrantCardService.getCardsByMigrantId(migrantId);
        
        ModelAndView mav = new ModelAndView("acceptedJobs");
        mav.addObject("jobs", acceptedJobs);
        mav.addObject("migrantCards", migrantCards);
        return mav;
    }
    
    
 // Migrant requests a job
    @PostMapping("/job/request/{jobId}")
    public String requestJob(@PathVariable Long jobId, HttpSession session) {

        // Get logged-in migrant ID from session
        Long migrantId = (Long) session.getAttribute("migrantId");
        if (migrantId == null) {
            return "redirect:/login"; // redirect if not logged in
        }

        JobDetails job = jobDetailsService.getJobById(jobId);
        if (job != null && "Waiting".equals(job.getJobStatus())) {

            // Set migrant and update status
            job.setMigrant(migrantService.getMigrantById(migrantId));
            job.setJobStatus("Requested");

            jobDetailsService.updateJob(job);
        }

        return "redirect:/job/migrant/list"; // redirect back to job list
    }
    
    
    @GetMapping("/job/contractor/requests")
    public ModelAndView viewRequestedJobs(HttpSession session) {
        // 1. Get contractorId from session
        Long contractorId = (Long) session.getAttribute("contractorId");

        if (contractorId == null) {
            // Handle case where contractor is not logged in
            return new ModelAndView("redirect:/login"); // or an error page
        }

        // 2. Fetch all jobs requested for this contractor
        List<JobDetails> requestedJobs = jobDetailsService.getRequestedJobsByContractor(contractorId);

        // 3. Fetch contractor info to show in JSP
        Contractor contractor = contractorService.getContractorById(contractorId);
        
        List<MigrantCard> migrantCards = migrantCardService.getAllMigrantCards();

        // 4. Prepare model and view
        ModelAndView mav = new ModelAndView("requestedJobsContractor"); // JSP page
        mav.addObject("jobs", requestedJobs);
        mav.addObject("contractor", contractor);
        mav.addObject("migrantCards", migrantCards);

        return mav;
    }

    @PostMapping("/requestJobCard")
    public String requestJobCard(@RequestParam("jobId") Long jobId) {
        // Update jobAction in DB
        jobService.requestJobCard(jobId);
        // Redirect to GET mapping to reload jobs
        return "redirect:/job/contractor/requests";
    }
    
    @GetMapping("admin/job/accepted")
    public ModelAndView viewAllAcceptedJobs()  {

        List<JobDetails> acceptedMigrantJobs = jobDetailsService.getAcceptedMigrantJobs();
        List<MigrantCard> migrantCards = migrantCardService.getAllMigrantCards();

        ModelAndView mav = new ModelAndView("adminAcceptedJob");
        mav.addObject("jobs", acceptedMigrantJobs);
        mav.addObject("migrantCards", migrantCards);
        return mav;
    }

}