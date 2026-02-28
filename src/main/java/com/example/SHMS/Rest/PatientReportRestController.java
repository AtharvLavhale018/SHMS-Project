package com.example.SHMS.Rest;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SHMS.DTO.Appointment;
import com.example.SHMS.DTO.Billing;
import com.example.SHMS.DTO.Patient;
import com.example.SHMS.DTO.Prescription;
import com.example.SHMS.Service.PatientReportService;

@RestController
@RequestMapping("/api/patientReport")
public class PatientReportRestController {

	@Autowired
	private PatientReportService reportService;
	
	
	@GetMapping("/{patientId}")
	public Optional<Patient> getPatient(@PathVariable Long patientId) {
		return reportService.getPatientDetails(patientId);
	}
	
	@GetMapping("/{patientId}/appointment")
	public List<Appointment> getAppointments(@PathVariable Long patientId){
		return reportService.getPatientsAppointments(patientId);
	}
	
	
	@GetMapping("/{patientId}/prescription")
	public List<Prescription> getPrescription(@PathVariable Long patientId){
		return reportService.getPatientPrescription(patientId);
	}
	
	
	@GetMapping("/{patientId}/billing")
	public List<Billing> getBilling(@PathVariable Long patientId) {
		return reportService.getPatientBill(patientId);
	}
	
	
	
}
