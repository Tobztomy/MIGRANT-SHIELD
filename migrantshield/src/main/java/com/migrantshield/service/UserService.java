package com.migrantshield.service;

import java.util.List;

import com.migrantshield.entity.Contractor;
import com.migrantshield.entity.Migrant;
import com.migrantshield.entity.PoliceStation;
import com.migrantshield.entity.User;

public interface UserService {
	User validateUser(String username, String password, String role);
    boolean registerUser(User user);
    void addPoliceStation(PoliceStation station);
    List<PoliceStation> getAllStations();
    void registerContractor(Contractor contractor, User user);
    void registerMigrant(Migrant migrant, User user);
}
