package com.example.SHMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.SHMS.DTO.Patient;
import com.example.SHMS.Service.PatientService;

@Controller
public class PatientController {

	@Autowired
	private PatientService patientService;
	
	
	//Display all patients
	
	@GetMapping("/patients")
	public ModelAndView listPatients() {
		
	List<Patient> list	= patientService.getAllPatients();
	ModelAndView mv = new ModelAndView();
	mv.addObject("patients",list);
	mv.setViewName("patientList");
	return mv;
		
	}
	
	
	// Show patient creation form / adding patient
	
	@GetMapping("/patients/new")
	public ModelAndView showCreateForm() {
		
		ModelAndView mv = new ModelAndView();
		mv.addObject("patient", new Patient());
		mv.setViewName("patientForm");
		return mv;
			
	}
	
	
	// Save new patient (Post)
	
	@PostMapping("/patients")
	public String savePatients(@ModelAttribute Patient patient) {
		
	patientService.createPatient(patient);
	return "redirect:/patients"; 
		 
	}
	
	
	// Show edit form for a patient
	
	@GetMapping("/patients/edit/{id}")
	public ModelAndView showEditForm(@PathVariable Long id) {
		
		Patient patient = patientService.getPatientById(id);
		ModelAndView mv = new ModelAndView();
		mv.addObject("patient", patient);
		mv.setViewName("patientForm");
		return mv; 
	}
	
	
	
	// Delete patient
	
	@GetMapping("/patients/delete/{id}")
	public String deletePatient(@PathVariable Long id) {
		
		patientService.deletePatient(id);
		return "redirect:/patients";
	}
	
	
	// View patient details
	
	@GetMapping("/patients/view/{id}")
	public ModelAndView viewPatient(@PathVariable Long id) {
		
		Patient patient = patientService.getPatientById(id);
		ModelAndView mv = new ModelAndView();
		mv.addObject("patient", patient);
		mv.setViewName("patientView");
		return mv;
		
	}
	
	
}
