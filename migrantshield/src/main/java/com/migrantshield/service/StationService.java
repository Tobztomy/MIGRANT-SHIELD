package com.migrantshield.service;

import com.migrantshield.entity.JobDetails;
import com.migrantshield.entity.Migrant;
import com.migrantshield.entity.PoliceStation;

public interface StationService {
	void sendMigrantDataToStation(PoliceStation policestation, Migrant migrant, JobDetails job);
}
