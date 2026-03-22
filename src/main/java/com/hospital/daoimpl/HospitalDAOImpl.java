package com.hospital.daoimpl;

import com.hospital.dao.HospitalDAO;
import com.hospital.entity.*;
import com.hospital.util.JPAUtil;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.time.LocalDate;
import java.util.List;

public class HospitalDAOImpl implements HospitalDAO {

    @Override
    public void addDoctor(Doctor doctor) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(doctor);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void addPatient(Patient patient) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(patient);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public void bookAppointment(Appointment appointment) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(appointment);
        em.getTransaction().commit();
        em.close();
    }

    @Override
    public List<Doctor> getAllDoctors() {
        EntityManager em = JPAUtil.getEntityManager();
        TypedQuery<Doctor> query = em.createQuery("SELECT d FROM Doctor d", Doctor.class);
        List<Doctor> list = query.getResultList();
        em.close();
        return list;
    }

    @Override
    public List<Patient> getAllPatients() {
        EntityManager em = JPAUtil.getEntityManager();
        TypedQuery<Patient> query = em.createQuery("SELECT p FROM Patient p", Patient.class);
        List<Patient> list = query.getResultList();
        em.close();
        return list;
    }

    @Override
    public List<Appointment> getAppointmentsByDoctor(int doctorId) {
        EntityManager em = JPAUtil.getEntityManager();
        TypedQuery<Appointment> query = em.createQuery(
                "SELECT a FROM Appointment a WHERE a.doctor.id = :docId", Appointment.class);
        query.setParameter("docId", doctorId);
        List<Appointment> list = query.getResultList();
        em.close();
        return list;
    }

    @Override
    public List<Patient> getPatientsByDate(LocalDate date) {
        EntityManager em = JPAUtil.getEntityManager();
        TypedQuery<Patient> query = em.createQuery(
                "SELECT a.patient FROM Appointment a WHERE a.date = :date", Patient.class);
        query.setParameter("date", date);
        List<Patient> list = query.getResultList();
        em.close();
        return list;
    }
}