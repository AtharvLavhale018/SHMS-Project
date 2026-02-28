package com.example.SHMS.DTO;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Patient {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private LocalDate dob;
	private String gender;
	private String contactInfo;
	private String email;
	private String bloodGroup;

	
	// for dashboard
	@Column(name = "`condition`")
	private String condition;
	private boolean admitted;
	private String state;
	
	
	@OneToMany(mappedBy = "patient" ,cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Vital> vitals;
	
	@OneToMany(mappedBy = "patient", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Prescription> prescriptions;
	
	@ManyToOne
	@JoinColumn(name = "doctor_id")
	private Doctor doctor;

	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	private String address;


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

	public LocalDate getDob() {
		return dob;
	}

	public void setDob(LocalDate dob) {
		this.dob = dob;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getContactInfo() {
		return contactInfo;
	}

	public void setContactInfo(String contactInfo) {
		this.contactInfo = contactInfo;
	}

	public String getCondition() {
		return condition;
	}

	public void setCondition(String condition) {
		this.condition = condition;
	}

	public boolean isAdmitted() {
		return admitted;
	}

	public void setAdmitted(boolean admitted) {
		this.admitted = admitted;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public List<Vital> getVital() {
		return vitals;
	}

	public void setVital(List<Vital> vital) {
		this.vitals = vital;
	}

	public List<Prescription> getPrescription() {
		return prescriptions;
	}

	public void setPrescription(List<Prescription> prescription) {
		this.prescriptions = prescription;
	}

	public List<Vital> getVitals() {
		return vitals;
	}

	public void setVitals(List<Vital> vitals) {
		this.vitals = vitals;
	}

	public List<Prescription> getPrescriptions() {
		return prescriptions;
	}

	public void setPrescriptions(List<Prescription> prescriptions) {
		this.prescriptions = prescriptions;
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = doctor;
	}

	public String getBloodGroup() {
		return bloodGroup;
	}

	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}
	
	 public Integer getAge() {
	        if (this.dob == null) {
	            return null;
	        }
	        return Period.between(this.dob, LocalDate.now()).getYears();
	    }

	 public LocalDate getLastVisit() {
	        return LocalDate.now().minusDays(30); // Example: 30 days ago
	    }
	  
	 public boolean isActive() {
	        return true; 
	    }
}
 