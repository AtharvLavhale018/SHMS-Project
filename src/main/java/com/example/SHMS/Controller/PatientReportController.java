package com.example.SHMS.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.SHMS.DTO.Appointment;
import com.example.SHMS.DTO.Billing;
import com.example.SHMS.DTO.BillingDTO;
import com.example.SHMS.DTO.Patient;
import com.example.SHMS.DTO.Prescription;
import com.example.SHMS.Repository.PatientRepository;
import com.example.SHMS.Service.PatientReportService;

@Controller
@RequestMapping("/patientReport")
public class PatientReportController {

	@Autowired
	private PatientReportService reportService;
	
	@Autowired
	private PatientRepository PatientRepo;
	
	
	// patient select page
	@GetMapping("/select")
	public String showSelectPatientPage(Model model) {
		List<Patient> patients = PatientRepo.findAll();
		model.addAttribute("patients", patients);
		return"selectPatientReport";
	}
	
	// patient report
	@GetMapping("/report")
	public String showPatientFullReport(@RequestParam("id") Long patientId,Model model) {
		
		Optional<Patient> patient = reportService.getPatientDetails(patientId);
		List<Appointment> appointment = reportService.getPatientsAppointments(patientId);
		List<Prescription> prescription = reportService.getPatientPrescription(patientId);
		List<Billing> billing = reportService.getPatientBill(patientId);
		
		List<Billing> originalBillings = reportService.getPatientBill(patientId);
		List<BillingDTO> billingDTOs = new ArrayList<>();
		for (Billing bill : originalBillings) {
		    BillingDTO dto = new BillingDTO(bill);
		    billingDTOs.add(dto);
		}
		model.addAttribute("billings", billingDTOs);

		
		model.addAttribute("patient", patient.get());
		model.addAttribute("appointments", appointment);
		model.addAttribute("prescriptions", prescription);
		model.addAttribute("billings", billing);
		
		return"patientReport";
	} 
	
	
	
	
	
}
