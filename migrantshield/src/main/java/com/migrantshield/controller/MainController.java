package com.migrantshield.controller;


import java.io.File;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.ModelAndView;

import com.migrantshield.entity.Contractor;
import com.migrantshield.entity.Migrant;
import com.migrantshield.entity.PoliceStation;
import com.migrantshield.entity.User;
import com.migrantshield.repository.PoliceStationRepository;
import com.migrantshield.service.ContractorService;
import com.migrantshield.service.MigrantService;
import com.migrantshield.service.UserService;

import jakarta.servlet.http.HttpSession;



@Controller
public class MainController {

	@Autowired
    private UserService userService;
	 @Autowired
	private PoliceStationRepository policeStationRepository;
	 @Autowired
	private MigrantService migrantService;
	 @Autowired
	private ContractorService contractorService;

	@GetMapping("/")
    public String home() {
        return "index"; 
    }
	
    // ---------------- LOGIN ----------------
    @GetMapping("/login")
    public ModelAndView loginPage() {
        ModelAndView mv = new ModelAndView("login");
        mv.addObject("user", new User());
        return mv;
    }

    @PostMapping("/login")
    public ModelAndView doLogin(@ModelAttribute("user") User user, HttpSession session) {
        ModelAndView mv = new ModelAndView("login");
        User valid = userService.validateUser(user.getUsername(), user.getPassword(), user.getRole());

        if (valid != null) {
        	session.setAttribute("loggedInUser", valid);
            if ("admin".equals(valid.getRole())) return new ModelAndView("redirect:/admin/home");
            if ("contractor".equals(valid.getRole())) return new ModelAndView("redirect:/contractor/home");
            if ("migrant".equals(valid.getRole())) return new ModelAndView("redirect:/migrant/home");
            if ("station".equals(valid.getRole())) return new ModelAndView("redirect:/station/home");
        }

        mv.addObject("error", "Invalid credentials!");
        return mv;
    }
    
    @GetMapping("/admin/home")
    public ModelAndView adminHome() {
        ModelAndView mv = new ModelAndView("adminhome");
        return mv;
    }
    

    // ---------------- ADMIN ADD STATION ----------------
    @GetMapping("/admin/addStation")
    public ModelAndView addStationPage() {
        ModelAndView mv = new ModelAndView("addStation");
        mv.addObject("station", new PoliceStation());
        return mv;
    }

    @PostMapping("/admin/addStation")
    public ModelAndView saveStation(@ModelAttribute PoliceStation station) {
        userService.addPoliceStation(station); // handles both tables
        ModelAndView mv = new ModelAndView("addStation");
        mv.addObject("success", "Station added successfully!");
        mv.addObject("station", new PoliceStation()); // clear form
        return mv;
    }

    @GetMapping("/signup/contractor")
    public ModelAndView contractorSignupPage() {
        ModelAndView mv = new ModelAndView("contractorSignup");

        Contractor contractor = new Contractor();
        contractor.setUser(new User()); // Initialize User to avoid NullPointerException
        contractor.setPoliceStation(new PoliceStation());
        mv.addObject("contractor", contractor);
        mv.addObject("stations", policeStationRepository.findAll());
        return mv;
    }

    // Handle Contractor form submission
    @PostMapping("/signup/contractor")
    public ModelAndView saveContractor(@ModelAttribute("contractor") Contractor contractor,@RequestParam("photoFile") MultipartFile photoFile) throws IOException{
        if (contractor.getUser() == null) {
            contractor.setUser(new User());
        }
        contractor.getUser().setRole("contractor");
        
     // Upload directory
        String uploadDir = new File("").getAbsolutePath() + "/uploads";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        


        // Save photo
        if (!photoFile.isEmpty()) {
            String photoFileName = System.currentTimeMillis() + "_" + photoFile.getOriginalFilename();
            photoFile.transferTo(new File(dir, photoFileName));
            contractor.setPhoto(photoFileName);
        }

        // Save contractor using your userService
        userService.registerContractor(contractor, contractor.getUser());

        ModelAndView mv = new ModelAndView("contractorSignup");
        mv.addObject("success", "Contractor registered successfully!");

        // Reset form
        Contractor newContractor = new Contractor();
        newContractor.setUser(new User());
        mv.addObject("contractor", newContractor);

        mv.addObject("stations", policeStationRepository.findAll());
        return mv;
    }
    
    @GetMapping("/contractor/home")
    public ModelAndView contractorHome(HttpSession session) {
        ModelAndView mv = new ModelAndView("contractorHome");

        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser != null) {
            // Fetch the Contractor entity using User ID
        	Contractor contractor = contractorService.getContractorByUserId(loggedInUser.getId());
            if (contractor != null) {
            	session.setAttribute("contractorId", contractor.getId());
                mv.addObject("contractor", contractor);
            } else {
                // Contractor not found for user
                mv.addObject("error", "contractor profile not found!");
            }
        } else {
            mv.setViewName("redirect:/login"); // not logged in
        }

        return mv;
    }
    
    @GetMapping("/contractor/profile/{id}")
    public ModelAndView viewContractorProfile(@PathVariable("id") Long id) {
        ModelAndView mv = new ModelAndView("contractor_profile"); 
        Contractor contractor = contractorService.getContractorById(id);
        mv.addObject("contractor", contractor);
        return mv;
    }
    
    @GetMapping("admin/contractor/profile/{id}")
    public ModelAndView viewAdminContractorProfile(@PathVariable("id") Long id) {
        ModelAndView mv = new ModelAndView("adminContractorProfile"); 
        Contractor contractor = contractorService.getContractorById(id);
        mv.addObject("contractor", contractor);
        return mv;
    }

 // GET: show edit form
    @GetMapping("/contractor/edit/{id}")
    public ModelAndView editContractorPage(@PathVariable("id") Long id) {
        ModelAndView mv = new ModelAndView("editContractor");
        Contractor contractor = contractorService.getContractorById(id);

        if (contractor != null) {
            mv.addObject("contractor", contractor);
            mv.addObject("stations", policeStationRepository.findAll());
        } else {
            mv.addObject("error", "Contractor not found!");
        }

        return mv;
    }

    // POST: update contractor
    @PostMapping("/contractor/edit")
    public ModelAndView updateContractor(
            @ModelAttribute("contractor") Contractor contractor,
            @RequestParam("photoFile") MultipartFile photoFile) throws IOException {

        // Fetch existing contractor from DB
        Contractor existing = contractorService.getContractorById(contractor.getId());

        if (existing == null) {
            ModelAndView mv = new ModelAndView("editContractor");
            mv.addObject("error", "Contractor not found!");
            return mv;
        }

        // Update fields
        existing.setName(contractor.getName());
        existing.setAadhaarNo(contractor.getAadhaarNo());
        existing.setPhoneNo(contractor.getPhoneNo());
        existing.setLocation(contractor.getLocation());
        existing.setDistrict(contractor.getDistrict());
        existing.setLicenseNo(contractor.getLicenseNo());
        existing.setPoliceStation(contractor.getPoliceStation());

        // Update User fields
        if (existing.getUser() != null) {
            existing.getUser().setUsername(contractor.getUser().getUsername());
            existing.getUser().setPassword(contractor.getUser().getPassword());
        }

        // Upload directory
        String uploadDir = new File("").getAbsolutePath() + "/uploads";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        // Update photo if new file is uploaded
        if (!photoFile.isEmpty()) {
            String photoFileName = System.currentTimeMillis() + "_" + photoFile.getOriginalFilename();
            photoFile.transferTo(new File(dir, photoFileName));
            existing.setPhoto(photoFileName);
        }

        // Save updated contractor
        contractorService.updateContractor(existing);

        return new ModelAndView("redirect:/contractor/profile/" + existing.getId());
    }

 // ---------------- MIGRANT SIGNUP ----------------
    @GetMapping("/signup/migrant")
    public ModelAndView migrantSignupPage() {
        ModelAndView mv = new ModelAndView("migrantSignup");
        Migrant migrant = new Migrant();
        migrant.setUser(new User()); // initialize User to avoid NullPointerException
        mv.addObject("migrant", migrant);
        mv.addObject("stations", policeStationRepository.findAll());
        return mv;
    }

    @PostMapping("/signup/migrant")
    public ModelAndView saveMigrant(
            @ModelAttribute("migrant") Migrant migrant,
            @RequestParam("photoFile") MultipartFile photoFile,
            @RequestParam("aadharCardFile") MultipartFile aadharCardFile) throws IOException {

        // Ensure User object exists
        if (migrant.getUser() == null) {
            migrant.setUser(new User());
        }
        migrant.getUser().setRole("migrant");
        migrant.setStatus("unemployed");
        // Upload directory
        String uploadDir = new File("").getAbsolutePath() + "/uploads";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        


        // Save photo
        if (!photoFile.isEmpty()) {
            String photoFileName = System.currentTimeMillis() + "_" + photoFile.getOriginalFilename();
            photoFile.transferTo(new File(dir, photoFileName));
            migrant.setPhoto(photoFileName);
        }

        // Save Aadhaar card
        if (!aadharCardFile.isEmpty()) {
            String aadharFileName = System.currentTimeMillis() + "_" + aadharCardFile.getOriginalFilename();
            aadharCardFile.transferTo(new File(dir, aadharFileName));
            migrant.setaadharCard(aadharFileName);
        }

        // Save user and migrant
        userService.registerMigrant(migrant, migrant.getUser());

        // Prepare ModelAndView
        ModelAndView mv = new ModelAndView("migrantSignup");
        mv.addObject("success", "Migrant registered successfully!");

        // Reset form
        Migrant newMigrant = new Migrant();
        newMigrant.setUser(new User());
        mv.addObject("migrant", newMigrant);

        // Load police stations
        mv.addObject("stations", policeStationRepository.findAll());

        return mv;
    }

    @GetMapping("/migrant/home")
    public ModelAndView migrantHome(HttpSession session) {
        ModelAndView mv = new ModelAndView("migrantHome");

        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser != null) {
            // Fetch the Migrant entity using User ID
            Migrant migrant = migrantService.getMigrantByUserId(loggedInUser.getId());
            if (migrant != null) {
            	session.setAttribute("migrantId", migrant.getId());
                mv.addObject("migrant", migrant);
            } else {
                // Migrant not found for user
                mv.addObject("error", "Migrant profile not found!");
            }
        } else {
            mv.setViewName("redirect:/login"); // not logged in
        }

        return mv;
    }


    
   
    @GetMapping("/migrant/profile/{id}")
    public ModelAndView viewMigrantProfile(@PathVariable("id") Long id) {
        ModelAndView mv = new ModelAndView("migrant_profile"); 
        Migrant migrant = migrantService.getMigrantById(id);
        mv.addObject("migrant", migrant);
        return mv;
    }
  
    @GetMapping("/admin/migrant/profile/{id}")
    public ModelAndView viewAdminMigrantProfile(@PathVariable("id") Long id) {
        ModelAndView mv = new ModelAndView("adminMigrantProfile"); 
        Migrant migrant = migrantService.getMigrantById(id);
        mv.addObject("migrant", migrant);
        return mv;
    }
    
    @GetMapping("/station/migrantProfile/{id}")
    public ModelAndView viewstationMigrantProfile(@PathVariable("id") Long id) {
        ModelAndView mv = new ModelAndView("stationMigrantProfile"); 
        Migrant migrant = migrantService.getMigrantById(id);
        mv.addObject("migrant", migrant);
        return mv;
    }

    @GetMapping("/migrant/list")
    public ModelAndView listMigrants() {
        ModelAndView mv = new ModelAndView("migrant_list"); // JSP page
        mv.addObject("migrants", migrantService.getAllMigrants());
        return mv;
    }
    
    
 // GET: show edit form
    @GetMapping("/migrant/edit/{id}")
    public ModelAndView editMigrantPage(@PathVariable("id") Long id) {
        ModelAndView mv = new ModelAndView("editMigrant");
        Migrant migrant = migrantService.getMigrantById(id);
        if (migrant != null) {
            mv.addObject("migrant", migrant);
            mv.addObject("stations", policeStationRepository.findAll());
        } else {
            mv.addObject("error", "Migrant not found!");
        }
        return mv;
    }

    @PostMapping("/migrant/edit")
    public ModelAndView updateMigrant(
            @ModelAttribute("migrant") Migrant migrant,
            @RequestParam("photoFile") MultipartFile photoFile,
            @RequestParam("aadharCardFile") MultipartFile aadharCardFile) throws IOException {

        // Fetch existing migrant from DB
        Migrant existing = migrantService.getMigrantById(migrant.getId());

        if (existing == null) {
            ModelAndView mv = new ModelAndView("editMigrant");
            mv.addObject("error", "Migrant not found!");
            return mv;
        }

        // Update fields
        existing.setName(migrant.getName());
        existing.setAge(migrant.getAge());
        existing.setPhoneNo(migrant.getPhoneNo());
        existing.setAadhaarNo(migrant.getAadhaarNo());
        existing.setLocation(migrant.getLocation());
        existing.setDistrict(migrant.getDistrict());
        existing.setState(migrant.getState());
       
       
        
        existing.setPoliceStation(migrant.getPoliceStation());

        
     // Update User fields
        if (existing.getUser() != null) {
            existing.getUser().setUsername(migrant.getUser().getUsername());
            existing.getUser().setPassword(migrant.getUser().getPassword());
        }
        
        String uploadDir = new File("").getAbsolutePath() + "/uploads";
        File dir = new File(uploadDir);
        if (!dir.exists()) dir.mkdirs();

        // Update photo only if a new file is uploaded
        if (!photoFile.isEmpty()) {
            String photoFileName = System.currentTimeMillis() + "_" + photoFile.getOriginalFilename();
            photoFile.transferTo(new File(dir, photoFileName));
            existing.setPhoto(photoFileName);
        }

        // Update Aadhaar only if a new file is uploaded
        if (!aadharCardFile.isEmpty()) {
            String aadharFileName = System.currentTimeMillis() + "_" + aadharCardFile.getOriginalFilename();
            aadharCardFile.transferTo(new File(dir, aadharFileName));
            existing.setaadharCard(aadharFileName);
        }

        // Save updated migrant
        migrantService.updateMigrant(existing);

        return new ModelAndView("redirect:/migrant/profile/" + existing.getId());
    }

 // Police Station Home Page
    @GetMapping("/station/home")
    public ModelAndView stationHome(HttpSession session) {
        ModelAndView mv = new ModelAndView("stationHome");

        User loggedInUser = (User) session.getAttribute("loggedInUser");
        if (loggedInUser != null) {
            // Fetch the PoliceStation associated with this user
            PoliceStation station = policeStationRepository.findByUserId(loggedInUser.getId());
            if (station != null) {
                mv.addObject("station", station);
            } else {
                mv.addObject("error", "Police Station profile not found!");
            }
        } else {
            mv.setViewName("redirect:/login"); // not logged in
        }

        return mv;
    }

    // Police Station Profile View
    @GetMapping("/station/profile/{id}")
    public ModelAndView viewStationProfile(@PathVariable("id") Long id) {
        ModelAndView mv = new ModelAndView("station_profile");
        PoliceStation station = policeStationRepository.findById(id).orElse(null);
        if (station != null) {
            mv.addObject("station", station);
        } else {
            mv.addObject("error", "Police Station not found!");
        }
        return mv;
    }
    
 // GET: Show edit form
    @GetMapping("/station/edit/{id}")
    public ModelAndView editStationPage(@PathVariable("id") Long id) {
        ModelAndView mv = new ModelAndView("editStation");
        PoliceStation station = policeStationRepository.findById(id).orElse(null);
        if (station != null) {
            mv.addObject("station", station);
        } else {
            mv.addObject("error", "Police Station not found!");
        }
        return mv;
    }

    // POST: Update station
    @PostMapping("/station/edit")
    public ModelAndView updateStation(@ModelAttribute("station") PoliceStation station) {
        PoliceStation existing = policeStationRepository.findById(station.getId()).orElse(null);
        if (existing == null) {
            ModelAndView mv = new ModelAndView("editStation");
            mv.addObject("error", "Police Station not found!");
            return mv;
        }

        // Update fields
        existing.setName(station.getName());
        existing.setLocation(station.getLocation());
        existing.setDistrict(station.getDistrict());
        existing.setState(station.getState());

        // Update User credentials
        if (existing.getUser() != null) {
            existing.getUser().setUsername(station.getUser().getUsername());
            existing.getUser().setPassword(station.getUser().getPassword());
        }

        // Save updated station
        policeStationRepository.save(existing);

        return new ModelAndView("redirect:/station/profile/" + existing.getId());
    }

    @GetMapping("/contractor/list")
    public ModelAndView listContractors() {
        ModelAndView mv = new ModelAndView("contractorList"); // JSP page name
        mv.addObject("contractors", contractorService.getAllContractors());
        return mv;
    }
    @GetMapping("/station/list")
    public ModelAndView listStations() {
        ModelAndView mv = new ModelAndView("stationList"); // JSP page name
        mv.addObject("stations", policeStationRepository.findAll());
        return mv;
    }
}
