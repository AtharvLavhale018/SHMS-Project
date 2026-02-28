package com.example.SHMS.Rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SHMS.DTO.Prescription;
import com.example.SHMS.Service.PrescriptionService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/prescription")
public class PrescriptionRestController {

	 @Autowired
	 private PrescriptionService prescriptionService;
	 
	 
	 // Creates Prescription
	 @PostMapping
	 public Prescription addPrescription(@RequestBody Prescription prescription) {
		 return prescriptionService.addPrescription(prescription);
	 }
	
	 
	 // fetch all prescriptions
	 @GetMapping
	 public List<Prescription> getAllPrescriptions() {
		 return prescriptionService.getAllPrescription(); 
	 } 
	 
	 
	 // get prescription by id
	 @GetMapping("/{id}")
	 public Prescription getPrescriptionById(@PathVariable Long id) {
		 return prescriptionService.getPrescriptionById(id);
	 }
	 
	 
	 // get prescription by patient id
	 @GetMapping("/patient/{patientId}")
	 public List<Prescription> getPrescriptionByPatientId(@PathVariable("patientId") Long patientId){
		 return prescriptionService.getPrescriptionByPatient(patientId);
	 }
	 
	 
	 // get prescription by doctor id
	 @GetMapping("/doctor/{doctorId}")
	 public List<Prescription> getPrescriptionByDoctorId(@PathVariable("doctorId") Long doctorId){
		 return prescriptionService.getPrescriptionByDoctor(doctorId); 
	 }
	 
	 
	 // update prescription by id
	 @PutMapping("/{id}")
	 public Prescription updatePrescription(@PathVariable Long id, @RequestBody Prescription prescription) {
		 return prescriptionService.updatePrecription(id, prescription);
	 }
	 
	 
	 // delete prescription by id
	 @DeleteMapping("/{id}")
	 public void deletePrescription(@PathVariable Long id) {
		 prescriptionService.deletePrescription(id);
	 }
	 
	 
}
