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
@Table(name = "contractor")
public class Contractor {
	
	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "contractor_id")
	    private Long id;

	    @Column(name = "contractor_name")
	    private String name;

	    @Column(name = "contractor_aadhaar_no")
	    private String aadhaarNo;

	    @Column(name = "contractor_photo")
	    private String photo;

	    @Column(name = "contractor_location")
	    private String location;

	    @Column(name = "contractor_district")
	    private String district;

	    @Column(name = "contractor_phone_no")
	    private String phoneNo;

	    @Column(name = "contractor_license_no")
	    private String licenseNo;

	    @ManyToOne
	    @JoinColumn(name = "station_id")
	    private PoliceStation policeStation;

	    @OneToOne
	    @JoinColumn(name = "user_id")
	    private User user;

	    public Contractor() {}
	    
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

		public String getPhoneNo() {
			return phoneNo;
		}

		public void setPhoneNo(String phoneNo) {
			this.phoneNo = phoneNo;
		}

		public String getLicenseNo() {
			return licenseNo;
		}

		public void setLicenseNo(String licenseNo) {
			this.licenseNo = licenseNo;
		}

		public PoliceStation getPoliceStation() {
			return policeStation;
		}

		public void setPoliceStation(PoliceStation policeStation) {
			this.policeStation = policeStation;
		}

		public User getUser() {
			return user;
		}

		public void setUser(User user) {
			this.user = user;
		}
	    
	    

}
