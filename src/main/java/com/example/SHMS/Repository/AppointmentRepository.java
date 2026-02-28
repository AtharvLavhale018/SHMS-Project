package com.example.SHMS.Repository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SHMS.DTO.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long>{

	List<Appointment> findByDoctorId(Long doctorId);

	List<Appointment> findByPatientId(Long patientId);

	List<Appointment> findByDate(LocalDate date);

	List<Appointment> findByTime(LocalTime time);
	
	List<Appointment> findByDescription(String description);
	
	List<Appointment> findByDoctorIdAndDate(Long doctorId, LocalDate date);

	
	long countByDate(LocalDate date);

}
 