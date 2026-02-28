package com.example.SHMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.SHMS.DTO.Appointment;
import com.example.SHMS.DTO.Doctor;
import com.example.SHMS.DTO.Patient;
import com.example.SHMS.Service.AppointmentService;
import com.example.SHMS.Service.DoctorService;
import com.example.SHMS.Service.PatientService;

@Controller
@RequestMapping("/doctorDash")
public class DoctorDashboardController {

   @Autowired
   private AppointmentService appointmentService;
    
   @Autowired
   private PatientService patientService;
   
   @Autowired
   private DoctorService doctorService;
 
  
    @GetMapping("/doctor/{id}")
    public String showDoctorDashboard(@PathVariable("id") Long doctorId, Model model) {
    	
        Doctor doctor = doctorService.getDoctorById(doctorId);
        if (doctor == null) {
            model.addAttribute("errorMsg", "Doctor not found");
            return "errorPage";
        }
        
        List<Appointment> todaysAppointments = appointmentService.getTodaysAppointments(doctorId);
        List<Patient> patients = patientService.getPatientsByDoctorId(doctorId);
        
        int completedToday = 0;
        int pendingToday = 0;
        int cancelledToday = 0;
        
        for(Appointment appt : todaysAppointments) {
            if(appt.getStatus() != null) {
                String status = appt.getStatus().toUpperCase();
                if(status.equals("COMPLETED")) {
                    completedToday++;
                }
                else if(status.equals("PENDING")) {
                    pendingToday++;
                }
                else if(status.equals("CANCELLED")) {
                    cancelledToday++;
                }   
            }
        }

        model.addAttribute("doctor", doctor); 
        model.addAttribute("appointments", todaysAppointments);
        model.addAttribute("patients", patients);

        model.addAttribute("patientCount", patients.size());
        model.addAttribute("todaysAppointmentsCount", todaysAppointments.size());
        model.addAttribute("upcomingAppointmentsCount", appointmentService.getUpcomingAppointmentsCount(doctorId));
        model.addAttribute("mostCommonDiagnosis", appointmentService.getMostCommonDiagnosisToday(doctorId));
        
        model.addAttribute("completedToday", completedToday);
        model.addAttribute("pendingToday", pendingToday);
        model.addAttribute("cancelledToday", cancelledToday);
        
        return "doctorDashboard"; 
    }
    
    @GetMapping("/doctor/{id}/appointments")
    public String viewDoctorAppointment(@PathVariable Long id, Model model) {
        Doctor doctor = doctorService.getDoctorById(id);
        
        if(doctor == null) {
            model.addAttribute("errorMsg", "Doctor not found");
            return "errorPage";
        }
        
        List<Appointment> appointments = appointmentService.getAppointmentsByDoctorId(id);
        
        model.addAttribute("doctor", doctor);
        model.addAttribute("appointments", appointments);
        
        return "doctorAppointments";
    }
     
    // Method to handle patient list specifically
    @GetMapping("/doctor/{id}/patients")
    public String getPatientList(@PathVariable("id") Long doctorId, Model model) {
        Doctor doctor = doctorService.getDoctorById(doctorId);
        if (doctor == null) {
            model.addAttribute("errorMsg", "Doctor not found");
            return "errorPage";
        }
        
        List<Patient> patients = patientService.getPatientsByDoctorId(doctorId);
        
        model.addAttribute("doctor", doctor);
        model.addAttribute("patients", patients);
        
        return "doctorDashboard";
    }
    
    @PostMapping("/appointment/{id}/status")
    public ResponseEntity<String> updateAppointmentStatus(@PathVariable Long id, @RequestParam String status) {
        Appointment appointment = appointmentService.getAppointmentById(id);
        if (appointment != null) {
            appointment.setStatus(status.toUpperCase());
            appointmentService.updateAppointment(id, appointment);
            return ResponseEntity.ok("Updated");
        }
        return ResponseEntity.notFound().build();
    }
}