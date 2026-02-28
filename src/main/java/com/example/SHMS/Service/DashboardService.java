package com.example.SHMS.Service;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.SHMS.Repository.AppointmentRepository;
import com.example.SHMS.Repository.DoctorRepository;
import com.example.SHMS.Repository.PatientRepository;
import com.example.SHMS.Repository.PrescriptionRepository;

@Service
public class DashboardService {

    @Autowired
    private PatientRepository patientRepo;

    @Autowired
    private DoctorRepository doctorRepo;

    @Autowired
    private AppointmentRepository appointmentRepo;

    @Autowired
    private PrescriptionRepository prescriptionRepo;

    public long getActivePatients() {
        long count = patientRepo.countByAdmitted(true);
        System.out.println("Active patients: " + count);
        return count;
    }

    public long getOnDutyDoctors() {
        long count = doctorRepo.countByOnDuty(true);
        System.out.println("On-duty doctors: " + count);
        return count;
    }

    public long getTodaysAppointments() {
        long count = appointmentRepo.countByDate(LocalDate.now());
        System.out.println("Today's Appointments: " + count);
        return count;
    }

    public long getPendingPrescriptions() {
        long count = prescriptionRepo.countByStatus("Pending");
        System.out.println("Pending Prescriptions: " + count);
        return count;
    }
} 