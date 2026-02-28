package com.example.SHMS.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SHMS.DTO.Doctor;
import com.example.SHMS.Repository.DoctorRepository;

@Service
public class DoctorService {

	@Autowired
	DoctorRepository doctorRepo;
	
	// Retrives a single doctor from there id
	public Doctor getDoctorById(Long id) {
		Optional<Doctor> opt = doctorRepo.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			return null;
		}
	}
	
	
	// Editing doctor details
	public Doctor updateDoctor(Long id, Doctor updtdDoctor) {
		Doctor existDoctor = getDoctorById(id);
		if(existDoctor != null) {
		existDoctor.setName(updtdDoctor.getName());
		existDoctor.setSpecialization(updtdDoctor.getSpecialization());
		existDoctor.setDepartment(updtdDoctor.getDepartment());
		return doctorRepo.save(existDoctor);
		}
		else {
			throw new RuntimeException("Doctor not found with id "+id); 
		}
		
	}
	
	
	
}
