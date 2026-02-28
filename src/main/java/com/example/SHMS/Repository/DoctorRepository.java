package com.example.SHMS.Repository;

import org.springframework.context.annotation.Primary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.SHMS.DTO.Doctor;

@Repository
@Primary 
public interface DoctorRepository extends JpaRepository<Doctor, Long> {
	long countByStatus(String status);
	long countByOnDuty(boolean onDuty);
}


