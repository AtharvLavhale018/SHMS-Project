package com.example.SHMS.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SHMS.DTO.Patient;
import com.example.SHMS.Repository.PatientRepository;

@Service
public class PatientService {

	@Autowired
	PatientRepository patientRepo;
	
	
	//Fetches and returns a list of all patients
	
	public List<Patient> getAllPatients(){
		return patientRepo.findAll(); 
	}
	
	
	//Retrieves a single patient by their unique ID
	
	public Patient getPatientById(Long id) {
		Optional<Patient> opt = patientRepo.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}
		else{
			return null; 
		}
		
	}
	
	
	//saves a new patient to the database
	
	public Patient createPatient(Patient patient) {
		
		return patientRepo.save(patient); 
	}
	
	
	//Updates patient details with provided data
	
	public Patient updatePatient(Long id, Patient patient) {
		
		Patient p = getPatientById(id);
		
		if(p != null) {
			p.setName(patient.getName());
			p.setDob(patient.getDob());
			p.setGender(patient.getGender());
			p.setContactInfo(patient.getContactInfo());
			p.setEmail(patient.getEmail());
			p.setAddress(patient.getAddress());
			p.setBloodGroup(patient.getBloodGroup());
			return patientRepo.save(p); 
		}
		else {
			throw new RuntimeException("Patient not found with ID: " + id);
		}
		
		
	}
	 
	
	// Removes patient record by ID
	
	public void deletePatient(Long id) {
		patientRepo.deleteById(id);
	}
	
	public List<Patient> getPatientsByDoctorId(Long doctorId) {
	    return patientRepo.findByDoctor_Id(doctorId);
	}
	
}
