package com.migrantshield.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.migrantshield.entity.Contractor;
import com.migrantshield.entity.Migrant;
import com.migrantshield.entity.PoliceStation;
import com.migrantshield.entity.User;
import com.migrantshield.repository.ContractorRepository;
import com.migrantshield.repository.MigrantRepository;
import com.migrantshield.repository.PoliceStationRepository;
import com.migrantshield.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService{
	@Autowired 
	private UserRepository userRepo;
    @Autowired 
    private PoliceStationRepository stationRepo;
    @Autowired 
    private ContractorRepository contractorRepo;
    @Autowired 
    private MigrantRepository migrantRepo;

    @Override
    public User validateUser(String username, String password, String role) {
        return userRepo.findByUsernameAndPasswordAndRole(username, password, role);
    }

    @Override
    public boolean registerUser(User user) {
        if (userRepo.findByUsername(user.getUsername()) != null) return false;
        userRepo.save(user);
        return true;
    }

    @Override
    public void addPoliceStation(PoliceStation station) {
        // Extract username/password from station object (e.g., through a temporary object or form)
        User user = station.getUser(); 
        user.setRole("station"); // assign role
        userRepo.save(user); // save to User table

        station.setUser(user); // associate saved user
        stationRepo.save(station); // save station details
    }

    @Override
    public List<PoliceStation> getAllStations() {
        return stationRepo.findAll();
    }

    @Override
    public void registerContractor(Contractor contractor, User user) {
        userRepo.save(user);
        contractor.setUser(user);
        contractorRepo.save(contractor);
    }

    @Override
    public void registerMigrant(Migrant migrant, User user) {
        userRepo.save(user);
        migrant.setUser(user);
        migrantRepo.save(migrant);
    }
}
