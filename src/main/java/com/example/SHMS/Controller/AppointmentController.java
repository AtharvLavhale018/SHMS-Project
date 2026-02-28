package com.example.SHMS.Controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.example.SHMS.DTO.Appointment;
import com.example.SHMS.Repository.DoctorRepository;
import com.example.SHMS.Repository.PatientRepository;
import com.example.SHMS.Service.AppointmentService;

@Controller
public class AppointmentController {

	@Autowired
	private AppointmentService appointmentService;
	
	@Autowired
	private DoctorRepository doctorRepository;

	@Autowired
	private PatientRepository patientRepository;
	
	// Display all appointments
	
	@GetMapping("/appointments")
	public ModelAndView displayAppointments() {
		
		List<Appointment> list = appointmentService.getAllAppointment();
		ModelAndView mv = new ModelAndView();
		mv.addObject("appointments",list);
		mv.setViewName("appointmentList");
		return mv;
	}
	
	
	
	// create a new appointment
	
	  @GetMapping("/appointments/new")
	    public String createAppointmentForm(Model model) {
	        model.addAttribute("appointment", new Appointment());
	        model.addAttribute("doctors", doctorRepository.findAll());
	        model.addAttribute("patients", patientRepository.findAll());
	        return "appointmentForm";
	    }

	
	
	
	//  Save a new appointment (Post)
	
	@PostMapping("/appointments")
	public String saveOrUpdateAppointment(@ModelAttribute Appointment appointment) {
	    appointment.setDoctor(doctorRepository.findById(appointment.getDoctor().getId()).orElse(null));
	    appointment.setPatient(patientRepository.findById(appointment.getPatient().getId()).orElse(null));
	    if (appointment.getId() != null) {
	        appointmentService.updateAppointment(appointment.getId(), appointment);
	    } else {
	        appointmentService.createAppointment(appointment);
	    }
	    
	    return "redirect:/appointments";
	}


	
	
	// edit an existing appointment
	
	@GetMapping("/appointments/edit/{id}")
	public ModelAndView editAppointment(@PathVariable Long id) {
	    Appointment apmt = appointmentService.getAppointmentById(id);
	    ModelAndView mv = new ModelAndView("appointmentForm");
	    mv.addObject("appointment", apmt);
	    mv.addObject("doctors", doctorRepository.findAll());
	    mv.addObject("patients", patientRepository.findAll());
	    return mv;
	}

	
	
	// Delete an appointment
	
	@GetMapping("/appointments/delete/{id}")
	public String deleteAppointment(@PathVariable Long id) {
		 appointmentService.deleteAppointment(id);
		 return "redirect:/appointments";
		
	}
	
	
	
	// View appointment details
	
	@GetMapping("/appointments/view/{id}")
	public ModelAndView viewAppointment(@PathVariable Long id) {
		Appointment apmt = appointmentService.getAppointmentById(id);
		ModelAndView mv = new ModelAndView();
		mv.addObject("appointment", apmt );
		mv.setViewName("appointmentView");
		return mv;
	}
	
	
	// Filter by Doctor
	
	@GetMapping("/appointments/doctor/{doctorId}")
	public ModelAndView filterByDoctorAppointment(@PathVariable Long doctorId) {
		
		List<Appointment> apmt = appointmentService.getAppointmentsByDoctorId(doctorId);
		ModelAndView mv = new ModelAndView();
		mv.addObject("appointments", apmt );
		mv.setViewName("appointmentList");
		return mv;
		
	}
	
	
	// Filter by Patient
	
	@GetMapping("/appointments/patient/{patientId}")
    public ModelAndView filterByPatientAppointment(@PathVariable Long patientId) {
		
		List<Appointment> apmt = appointmentService.getAppointmentsByPatientId(patientId);
		ModelAndView mv = new ModelAndView();
		mv.addObject("appointments", apmt );
		mv.setViewName("appointmentList");
		return mv;
		
	}
	
	
	
	// Filter by Date
	
	@GetMapping("/appointments/date/{date}")
    public ModelAndView filterByDateAppointment(@PathVariable LocalDate date) {
		
		List<Appointment> apmt = appointmentService.getAppointmentsByDate(date);
		ModelAndView mv = new ModelAndView();
		mv.addObject("appointments", apmt );
		mv.setViewName("appointmentList");
		return mv;
		
	}
	
	
	// Filter by Time
	
	@GetMapping("/appointments/time/{time}")
    public ModelAndView filterByTimeAppointment(@PathVariable @DateTimeFormat(pattern = "HH:mm") LocalTime time) {
		
		List<Appointment> apmt = appointmentService.getAppointmentsByTime(time);
		ModelAndView mv = new ModelAndView();
		mv.addObject("appointments", apmt );
		mv.setViewName("appointmentList");
		return mv;
		
	}


	
}
