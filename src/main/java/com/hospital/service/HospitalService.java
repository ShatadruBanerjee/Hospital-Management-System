package com.hospital.service;

import com.hospital.dao.HospitalDAO;
import com.hospital.daoimpl.HospitalDAOImpl;
import com.hospital.entity.*;

import java.time.LocalDate;
import java.util.List;

public class HospitalService {
    private HospitalDAO dao = new HospitalDAOImpl();

    public void addDoctor(Doctor doctor) { 
    	dao.addDoctor(doctor); 
    }
    public void addPatient(Patient patient) { 
    	dao.addPatient(patient); 
    }
    public void bookAppointment(Appointment appointment) { 
    	dao.bookAppointment(appointment); 
    }
    public List<Doctor> getAllDoctors() { 
    	return dao.getAllDoctors(); 
    }
    public List<Patient> getAllPatients() { 
    	return dao.getAllPatients(); 
    }
    public List<Appointment> getAppointmentsByDoctor(int doctorId) {
    	return dao.getAppointmentsByDoctor(doctorId); 
    }
    public List<Patient> getPatientsByDate(LocalDate date) { 
    	return dao.getPatientsByDate(date); 
    }
}