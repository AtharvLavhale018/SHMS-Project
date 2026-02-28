package com.example.SHMS.Rest;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.SHMS.Service.DashboardService;

import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardRestController {

    @Autowired
    private DashboardService dashboardService; 

    @GetMapping("/stats")
    public Map<String, Long> getDashboardStats() {
        Map<String, Long> stats = new HashMap<>();
        stats.put("activePatients", dashboardService.getActivePatients());
        stats.put("onDutyDoctors", dashboardService.getOnDutyDoctors());
        stats.put("todaysAppointments", dashboardService.getTodaysAppointments());
        stats.put("pendingPrescriptions", dashboardService.getPendingPrescriptions());
        return stats;
    } 
}
