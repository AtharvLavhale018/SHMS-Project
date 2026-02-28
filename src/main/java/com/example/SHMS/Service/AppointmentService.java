package com.example.SHMS.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SHMS.DTO.Appointment;
import com.example.SHMS.Repository.AppointmentRepository;


@Service 
public class AppointmentService {

	@Autowired 
	AppointmentRepository appointmentRepo;
	
	
	
	// returns all appointments
	
	public List<Appointment> getAllAppointment(){
		
		return appointmentRepo.findAll(); 
		
	}
	
	
	// Fetching a single Appointment by ID
	
	public Appointment getAppointmentById(Long id) {
		
		Optional<Appointment> opt = appointmentRepo.findById(id);
		if(opt != null) {
			return opt.get();
		}
		else {
			return null;
		}
		
	}
	
	
	
	// Saves a new Appointment
	
	public Appointment createAppointment(Appointment appointment) {
		
		if(appointment.getStatus() == null || appointment.getStatus().isBlank()) {
			appointment.setStatus("Pending");
		}
		
		return appointmentRepo.save(appointment);
	}
	
	
	//Update Appointment details
	
	public Appointment updateAppointment(Long id,Appointment appointment) {
		
	Appointment apmt = getAppointmentById(id);
	if(apmt != null) {
		apmt.setDate(appointment.getDate());
		apmt.setTime(appointment.getTime());
		apmt.setDoctor(appointment.getDoctor());
		apmt.setPatient(appointment.getPatient());
		apmt.setStatus(appointment.getStatus());
		apmt.setDescription(appointment.getDescription());
		return appointmentRepo.save(apmt);
	}
	else {
		throw new RuntimeException("Appointment not found with ID: " + id);
	}
	
	}
	
	
	
	// Delete Appointment
	
	public void deleteAppointment(Long id) {
		appointmentRepo.deleteById(id);
	}
	
	
	
	// get Appointment by Doctor
	
	public List<Appointment> getAppointmentsByDoctorId(Long doctorId){
		
		return appointmentRepo.findByDoctorId(doctorId);
	}
	
	
	// get Appointment by Patient
	
	public List<Appointment> getAppointmentsByPatientId(Long patientId){
		
		return appointmentRepo.findByPatientId(patientId);
	}
	
	
	// get appointment by date
	
    public List<Appointment> getAppointmentsByDate(LocalDate date){
		
		return appointmentRepo.findByDate(date);
	}
	
	
    // get Appointment by time
    
    public List<Appointment> getAppointmentsByTime(LocalTime time){
		
		return appointmentRepo.findByTime(time);
	}

    
    // get Appointment by description
    
    public List<Appointment> getAppointmentsByDescription(String description){
		
		return appointmentRepo.findByDescription(description);
	}



 // Get today's appointments for a doctor
    public List<Appointment> getTodaysAppointments(Long doctorId) {
        LocalDate today = LocalDate.now();
        List<Appointment> allAppointments = appointmentRepo.findByDoctorId(doctorId);
        List<Appointment> todaysAppointments = new ArrayList<>();

        for (Appointment appt : allAppointments) {
            if (appt.getDate() != null && appt.getDate().isEqual(today)) {
                todaysAppointments.add(appt);
            }
        }

        return todaysAppointments;
    }

    // Count upcoming appointments for a doctor
    public long getUpcomingAppointmentsCount(Long doctorId) {
        LocalDate today = LocalDate.now();
        List<Appointment> allAppointments = appointmentRepo.findByDoctorId(doctorId);
        long count = 0;

        for (Appointment appt : allAppointments) {
            if (appt.getDate() != null && appt.getDate().isAfter(today)) {
                count++;
            }
        }

        return count;
    }

    // Find most common diagnosis for today's appointments
    public String getMostCommonDiagnosisToday(Long doctorId) {
        LocalDate today = LocalDate.now();
        List<Appointment> allAppointments = appointmentRepo.findByDoctorId(doctorId);

        List<String> diagnoses = new ArrayList<>();
        List<Integer> counts = new ArrayList<>();

        for (Appointment appt : allAppointments) {
            if (appt.getDate() != null && appt.getDate().isEqual(today)) {
                String diagnosis = appt.getDescription();
                if (diagnosis != null && !diagnosis.isBlank()) {
                    if (!diagnoses.contains(diagnosis)) {
                        diagnoses.add(diagnosis);
                        counts.add(1);
                    } else {
                        int index = diagnoses.indexOf(diagnosis);
                        counts.set(index, counts.get(index) + 1);
                    }
                }
            }
        }

        if (diagnoses.isEmpty()) {
            return "No diagnosis today";
        }

        String mostCommon = diagnoses.get(0);
        int max = counts.get(0);

        for (int i = 1; i < counts.size(); i++) {
            if (counts.get(i) > max) {
                max = counts.get(i);
                mostCommon = diagnoses.get(i);
            }
        }

        return mostCommon;
    }
    

    
}
