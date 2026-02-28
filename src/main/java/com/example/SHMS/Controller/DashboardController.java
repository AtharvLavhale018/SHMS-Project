package com.example.SHMS.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.SHMS.Service.DashboardService;

@Controller
public class DashboardController {
 
    @Autowired
    private DashboardService dashboardService;

    @GetMapping("/reception/dashboard")
    public String showDashboard(Model model) { 
    	long activePatients = dashboardService.getActivePatients();
        long onDutyDoctors = dashboardService.getOnDutyDoctors();
        long todaysAppointments = dashboardService.getTodaysAppointments();
        long pendingPrescriptions = dashboardService.getPendingPrescriptions();

        model.addAttribute("activePatients", activePatients);
        model.addAttribute("onDutyDoctors", onDutyDoctors);
        model.addAttribute("todaysAppointments", todaysAppointments);
        model.addAttribute("pendingPrescriptions", pendingPrescriptions);

        return "dashboard"; 
    }
}
