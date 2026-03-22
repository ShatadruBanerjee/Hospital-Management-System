package com.hospital;

import com.hospital.entity.*;
import com.hospital.service.HospitalService;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        HospitalService service = new HospitalService();

        while (true) {
            System.out.println("\n--- Hospital Management System ---");
            System.out.println("1. Add Doctor");
            System.out.println("2. Add Patient");
            System.out.println("3. Book Appointment");
            System.out.println("4. List Appointments of a Doctor");
            System.out.println("5. List Patients on a Date");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    System.out.print("Enter Doctor Name: ");
                    String docName = sc.nextLine();
                    service.addDoctor(new Doctor(docName));
                    System.out.println("Doctor added successfully.");
                    break;

                case 2:
                    System.out.print("Enter Patient Name: ");
                    String patName = sc.nextLine();
                    service.addPatient(new Patient(patName));
                    System.out.println("Patient added successfully.");
                    break;

                case 3:
                    List<Doctor> doctors = service.getAllDoctors();
                    List<Patient> patients = service.getAllPatients();

                    System.out.println("Doctors:");
                    doctors.forEach(d -> System.out.println(d.getId() + ". " + d.getName()));
                    System.out.print("Enter Doctor ID: ");
                    int docId = sc.nextInt();

                    System.out.println("Patients:");
                    patients.forEach(p -> System.out.println(p.getId() + ". " + p.getName()));
                    System.out.print("Enter Patient ID: ");
                    int patId = sc.nextInt();

                    System.out.print("Enter Appointment Date (YYYY-MM-DD): ");
                    String dateStr = sc.next();
                    LocalDate date = LocalDate.parse(dateStr);

                    Doctor doctor = doctors.stream().filter(d -> d.getId() == docId).findFirst().orElse(null);
                    Patient patient = patients.stream().filter(p -> p.getId() == patId).findFirst().orElse(null);

                    if (doctor != null && patient != null) {
                        service.bookAppointment(new Appointment(date, doctor, patient));
                        System.out.println("Appointment booked successfully.");
                    } else {
                        System.out.println("Invalid Doctor or Patient ID.");
                    }
                    break;

                case 4:
                    doctors = service.getAllDoctors();
                    doctors.forEach(d -> System.out.println(d.getId() + ". " + d.getName()));
                    System.out.print("Enter Doctor ID: ");
                    int dId = sc.nextInt();
                    List<Appointment> appointments = service.getAppointmentsByDoctor(dId);
                    if (appointments.isEmpty()) System.out.println("No appointments found.");
                    else appointments.forEach(a ->
                            System.out.println(a.getPatient().getName() + " on " + a.getDate()));
                    break;

                case 5:
                    System.out.print("Enter Date (YYYY-MM-DD): ");
                    String dStr = sc.next();
                    LocalDate localDate = LocalDate.parse(dStr);
                    List<Patient> patientsByDate = service.getPatientsByDate(localDate);
                    if (patientsByDate.isEmpty()) System.out.println("No patients found.");
                    else patientsByDate.forEach(p -> System.out.println(p.getName()));
                    break;

                case 6:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}