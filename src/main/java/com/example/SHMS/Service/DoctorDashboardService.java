package com.example.SHMS.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SHMS.DTO.Appointment;
import com.example.SHMS.DTO.Doctor;
import com.example.SHMS.DTO.Patient;
import com.example.SHMS.Repository.AppointmentRepository;
import com.example.SHMS.Repository.DoctorRepository;
import com.example.SHMS.Repository.PatientRepository;
import com.example.SHMS.Repository.PrescriptionRepository;

@Service
public class DoctorDashboardService {

	
	@Autowired
	private AppointmentRepository appointmentRepo;
	
	@Autowired
	private PatientRepository patientRepo;
	
	@Autowired
	private DoctorRepository doctorRepo;
	 
	public List<Appointment> getTodaysAppointments(Long doctorId) {
        LocalDate today = LocalDate.now();
        return appointmentRepo.findByDoctorId(doctorId).stream() 
                .filter(a -> a.getDate().isEqual(today))
                .toList();
    }

    // List all patients assigned to a doctor
    public List<Patient> getPatientsForDoctor(Long doctorId) {
        return patientRepo.findByDoctor_Id(doctorId);
    }

    // Count total patients for a doctor
    public long countPatientsForDoctor(Long doctorId) {
        return patientRepo.findByDoctor_Id(doctorId).size();
    }
	
    public Doctor getDoctorById(Long doctorId) {
        return doctorRepo.findById(doctorId).orElse(null);
    }
	
	 
	
	
	
	
}
