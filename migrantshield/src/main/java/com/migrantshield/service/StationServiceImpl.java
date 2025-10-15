package com.migrantshield.service;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.migrantshield.entity.JobDetails;
import com.migrantshield.entity.Migrant;
import com.migrantshield.entity.PoliceStation;

@Service
public class StationServiceImpl implements StationService{
	@Override
    public void sendMigrantDataToStation(PoliceStation policestation, Migrant migrant, JobDetails job) {
        // Prepare data payload
        Map<String, Object> data = new HashMap<>();
        data.put("migrantId", migrant.getId());
        data.put("migrantName", migrant.getName());
        data.put("jobId", job.getJobId());
        data.put("jobDescription", job.getJobDescription());

        // Simulate sending to station (e.g., API call or messaging system)
        System.out.println("Sending migrant data to station: " + policestation.getName());
        System.out.println(data);

        // Example: actual HTTP request to station API
        // HttpClient.post(station.getApiUrl(), data);
    }
}
