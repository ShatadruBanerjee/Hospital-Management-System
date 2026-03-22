package com.hospital.dao;

import com.hospital.entity.*;
import java.time.LocalDate;
import java.util.List;

public interface HospitalDAO {
    void addDoctor(Doctor doctor);
    void addPatient(Patient patient);
    void bookAppointment(Appointment appointment);
    List<Doctor> getAllDoctors();
    List<Patient> getAllPatients();
    List<Appointment> getAppointmentsByDoctor(int doctorId);
    List<Patient> getPatientsByDate(LocalDate date);
}