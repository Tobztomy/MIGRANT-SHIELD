package com.migrantshield.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "migrant")
public class Migrant {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "migrant_id")
    private Long id;

    @Column(name = "migrant_name")
    private String name;

    @Column(name = "migrant_age")
    private Integer age;

    @Column(name = "migrant_phone_no")
    private String phoneNo;

    @Column(name = "migrant_location")
    private String location;

    @Column(name = "migrant_district")
    private String district;

    @Column(name = "migrant_state")
    private String state;

    @Column(name = "migrant_aadhaar_no")
    private String aadhaarNo;

    @Column(name = "migrant_photo")
    private String photo;

    @Column(name = "migrant_aadhar_card")
    private String aadharCard;

    @Column(name = "migrant_status")
    private String status;
    
    
    @ManyToOne
    @JoinColumn(name = "station_id")
    private PoliceStation policeStation;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    public Migrant() {}
    
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Integer getAge() {
		return age;
	}

	public void setAge(Integer age) {
		this.age = age;
	}

	public String getPhoneNo() {
		return phoneNo;
	}

	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getDistrict() {
		return district;
	}

	public void setDistrict(String district) {
		this.district = district;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getAadhaarNo() {
		return aadhaarNo;
	}

	public void setAadhaarNo(String aadhaarNo) {
		this.aadhaarNo = aadhaarNo;
	}

	public String getPhoto() {
		return photo;
	}

	public void setPhoto(String photo) {
		this.photo = photo;
	}

	public String getaadharCard() {
		return aadharCard;
	}

	public void setaadharCard(String aadharCard) {
		this.aadharCard = aadharCard;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	public PoliceStation getPoliceStation() { 
		return policeStation; 
	}
    public void setPoliceStation(PoliceStation policeStation) { 
    	this.policeStation = policeStation;
    }


}
