package com.example.SHMS.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.SHMS.DTO.Prescription;
import com.example.SHMS.Repository.PrescriptionRepository;

@Service
public class PrescriptionService {

	@Autowired
	PrescriptionRepository prescriptionRepo;

	// add Prescription

	public Prescription addPrescription(@RequestBody Prescription prescription) {

		return prescriptionRepo.save(prescription);

	}

	// get by Prescription by ID

	public Prescription getPrescriptionById(Long id) {

		return prescriptionRepo.findById(id)
				.orElseThrow(() -> new RuntimeException("Prescription Not Found"));
	}

	// fetch all prescriptions

	public List<Prescription> getAllPrescription() {
		return prescriptionRepo.findAll();
	}

	// fetch prescription by patient id

	public List<Prescription> getPrescriptionByPatient(Long patientId) {
		return prescriptionRepo.findByPatientId(patientId);
	}

	// fetch prescription by doctor id

	public List<Prescription> getPrescriptionByDoctor(Long doctorId) {
		return prescriptionRepo.findByDoctorId(doctorId);
	}

	// update prescription

	public Prescription updatePrecription(Long id, Prescription prescription) {
		Prescription prescr = getPrescriptionById(id);

		if (prescr != null) {
			prescr.setDate(prescription.getDate());
			prescr.setNotes(prescription.getNotes());
			prescr.setPatient(prescription.getPatient());
			prescr.setDoctor(prescription.getDoctor());
			prescr.setMedicines(prescription.getMedicines());
			prescr.setDosage(prescription.getDosage());
			prescr.setDuration(prescription.getDuration());
			return prescriptionRepo.save(prescr);
		} else {
			throw new RuntimeException("Prescription not found with ID: " + id);
		}

	}

	// Deleting prescription by id

	public void deletePrescription(Long id) {
		prescriptionRepo.deleteById(id);

	}

}
