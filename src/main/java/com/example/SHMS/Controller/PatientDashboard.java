package com.example.SHMS.Controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PatientDashboard {

	// patient select page
		@GetMapping("/patientDash")
		public String showPatientDashboard(Model model) {
			
			
			model.addAttribute("patient", "Atharv");
			model.addAttribute("heartRate", 78);
			model.addAttribute("bloodPressure", "120/80");
			model.addAttribute("upcomingAppointments", List.of("15 Aug 2025", "20 Aug 2025"));
			
			return"patientDashboard";
		}
	
}
