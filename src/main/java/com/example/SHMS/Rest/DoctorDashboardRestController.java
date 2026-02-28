package com.example.SHMS.Rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.SHMS.DTO.Appointment;
import com.example.SHMS.DTO.Patient;
import com.example.SHMS.Service.DoctorDashboardService;

@RestController
@RequestMapping("/api/doctorDash")

public class DoctorDashboardRestController {

	@Autowired
	private DoctorDashboardService doctorDashboardService;
	
	 @GetMapping("/doctor/{id}/appointments/today")
	    public List<Appointment> getTodaysAppointments(@PathVariable("id") Long doctorId) {
	        return doctorDashboardService.getTodaysAppointments(doctorId);
	    }

	  
	    @GetMapping("/doctor/{id}/patients")
	    public List<Patient> getPatientsForDoctor(@PathVariable("id") Long doctorId) {
	        return doctorDashboardService.getPatientsForDoctor(doctorId);
	    }

	    
	    @GetMapping("/doctor/{id}/patients/count")
	    public long countPatientsForDoctor(@PathVariable("id") Long doctorId) {
	        return doctorDashboardService.countPatientsForDoctor(doctorId);
	    }
	
	
}
