package com.example.SHMS.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SHMS.DTO.Vital;

public interface VitalRepository extends JpaRepository<Vital, Long>{
	
	List<Vital> findByPatientId(Long patientId); 

}
