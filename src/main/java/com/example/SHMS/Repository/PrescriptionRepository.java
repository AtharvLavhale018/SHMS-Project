package com.example.SHMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SHMS.DTO.Prescription;

public interface PrescriptionRepository extends JpaRepository<Prescription, Long>{

	List<Prescription> findByPatientId(Long patientId);

	List<Prescription> findByDoctorId(Long doctorId);

	long countByStatus(String status);
	
}
