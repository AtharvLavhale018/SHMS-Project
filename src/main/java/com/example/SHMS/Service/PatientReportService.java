package com.example.SHMS.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SHMS.DTO.Appointment;
import com.example.SHMS.DTO.Billing;
import com.example.SHMS.DTO.Patient;
import com.example.SHMS.DTO.Prescription;
import com.example.SHMS.Repository.AppointmentRepository;
import com.example.SHMS.Repository.BillingRepository;
import com.example.SHMS.Repository.PatientRepository;
import com.example.SHMS.Repository.PrescriptionRepository;

@Service
public class PatientReportService {

	@Autowired
	private PatientRepository patientRepo;
	
	@Autowired
	private AppointmentRepository appointmentRepo;
	
	@Autowired
	private BillingRepository billingRepo;
	
	@Autowired
	private PrescriptionRepository prescriptionRepo;
	
	
	// get patient details
	public Optional<Patient> getPatientDetails(Long patientId) {
		return patientRepo.findById(patientId);
	}
	
	
	// get all appointments of patient
	public List<Appointment> getPatientsAppointments(Long patientId){
		return appointmentRepo.findByPatientId(patientId);
	}
	
	
	// get all prescription of patient
	public List<Prescription> getPatientPrescription(Long patientId){
		return prescriptionRepo.findByPatientId(patientId);
	}
	
	
	// get bill of patient
	public List<Billing> getPatientBill(Long patientId){
		return billingRepo.findByPatientId(patientId);
	}
	
}
