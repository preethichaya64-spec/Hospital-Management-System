
package com.hospital.main;

import java.sql.SQLException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Scanner;

import com.hospital.model.Patient;
import com.hospital.model.Doctor;
import com.hospital.model.Appointment;

import com.hospital.dao.PatientDAO;
import com.hospital.dao.DoctorDAO;
import com.hospital.dao.AppointmentDAO;

public class Main {

    static Scanner sc = new Scanner(System.in);

    static PatientDAO patientDAO = new PatientDAO();
    static DoctorDAO doctorDAO = new DoctorDAO();
    static AppointmentDAO appointmentDAO = new AppointmentDAO();

    public static void main(String[] args) {

        int choice = -1;

        do {
            System.out.println("\n========== HOSPITAL MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient By ID");
            System.out.println("4. Search Patient By Name");
            System.out.println("5. Update Patient");
            System.out.println("6. Delete Patient");

            System.out.println("\n7. Add Doctor");
            System.out.println("8. View All Doctors");
            System.out.println("9. Search Doctor By ID");
            System.out.println("10. Search Doctor By Specialization");
            System.out.println("11. Update Doctor");
            System.out.println("12. Delete Doctor");

            System.out.println("\n13. Book Appointment");
            System.out.println("14. View All Appointments");
            System.out.println("15. Update Appointment Status");
            System.out.println("16. Delete Appointment");

            System.out.println("\n0. Exit");
            System.out.print("Enter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        addPatient();
                        break;

                    case 2:
                        viewAllPatients();
                        break;

                    case 3:
                        searchPatientById();
                        break;

                    case 4:
                        searchPatientByName();
                        break;

                    case 5:
                        updatePatient();
                        break;

                    case 6:
                        deletePatient();
                        break;

                    case 7:
                        addDoctor();
                        break;

                    case 8:
                        viewAllDoctors();
                        break;

                    case 9:
                        searchDoctorById();
                        break;

                    case 10:
                        searchDoctorBySpecialization();
                        break;

                    case 11:
                        updateDoctor();
                        break;

                    case 12:
                        deleteDoctor();
                        break;

                    case 13:
                        bookAppointment();
                        break;

                    case 14:
                        viewAllAppointments();
                        break;

                    case 15:
                        updateAppointmentStatus();
                        break;

                    case 16:
                        deleteAppointment();
                        break;

                    case 0:
                        System.out.println("Thank you for using Hospital Management System!");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");

            } catch (SQLException e) {

                if (e.getErrorCode() == 1062) {
                    System.out.println("This doctor already has an appointment at that date and time.");
                } else if (e.getErrorCode() == 1451) {
                    System.out.println("Cannot delete this record because appointments are linked to it.");
                } else if (e.getErrorCode() == 1452) {
                    System.out.println("Invalid patient ID or doctor ID.");
                } else {
                    System.out.println("Database error: " + e.getMessage());
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Invalid input: " + e.getMessage());
            }

        } while (choice != 0);

        sc.close();
    }

    // ================= PATIENT OPERATIONS =================

    static void addPatient() throws SQLException {

        System.out.println("\n--- Add Patient ---");

        System.out.print("Enter patient name: ");
        String name = sc.nextLine();

        System.out.print("Enter age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        if (age < 1 || age > 120 || !phone.matches("[0-9]{10}")
                || name.trim().isEmpty() || gender.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter valid patient details.");
        }

        Patient p = new Patient(0, name, age, gender, phone);

        if (patientDAO.addPatient(p)) {
            System.out.println("Patient added successfully!");
        } else {
            System.out.println("Patient could not be added.");
        }
    }

    static void viewAllPatients() throws SQLException {

        System.out.println("\n--- All Patients ---");

        List<Patient> patients = patientDAO.getAllPatients();

        if (patients.isEmpty()) {
            System.out.println("No patients found.");
        } else {
            for (Patient p : patients) {
                System.out.println("--------------------------------");
                System.out.println("Patient ID : " + p.getPatientId());
                System.out.println("Name       : " + p.getName());
                System.out.println("Age        : " + p.getAge());
                System.out.println("Gender     : " + p.getGender());
                System.out.println("Phone      : " + p.getPhone());
            }
        }
    }

    static void searchPatientById() throws SQLException {

        System.out.print("Enter patient ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Patient p = patientDAO.getPatientById(id);

        if (p == null) {
            System.out.println("Patient not found.");
        } else {
            System.out.println("Patient ID : " + p.getPatientId());
            System.out.println("Name       : " + p.getName());
            System.out.println("Age        : " + p.getAge());
            System.out.println("Gender     : " + p.getGender());
            System.out.println("Phone      : " + p.getPhone());
        }
    }

    static void searchPatientByName() throws SQLException {

        System.out.print("Enter patient name: ");
        String name = sc.nextLine();

        List<Patient> patients = patientDAO.searchPatientByName(name);

        if (patients.isEmpty()) {
            System.out.println("No matching patients found.");
        } else {
            for (Patient p : patients) {
                System.out.println("ID: " + p.getPatientId()
                        + " | Name: " + p.getName()
                        + " | Age: " + p.getAge()
                        + " | Gender: " + p.getGender()
                        + " | Phone: " + p.getPhone());
            }
        }
    }

    static void updatePatient() throws SQLException {

        System.out.print("Enter patient ID to update: ");
        int id = Integer.parseInt(sc.nextLine());

        Patient existing = patientDAO.getPatientById(id);

        if (existing == null) {
            System.out.println("Patient not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = sc.nextLine();

        System.out.print("Enter new age: ");
        int age = Integer.parseInt(sc.nextLine());

        System.out.print("Enter new gender: ");
        String gender = sc.nextLine();

        System.out.print("Enter new phone number: ");
        String phone = sc.nextLine();

        if (age < 1 || age > 120 || !phone.matches("[0-9]{10}")
                || name.trim().isEmpty() || gender.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter valid patient details.");
        }

        Patient p = new Patient(id, name, age, gender, phone);

        if (patientDAO.updatePatient(p)) {
            System.out.println("Patient updated successfully!");
        } else {
            System.out.println("Patient could not be updated.");
        }
    }

    static void deletePatient() throws SQLException {

        System.out.print("Enter patient ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        if (patientDAO.deletePatient(id)) {
            System.out.println("Patient deleted successfully!");
        } else {
            System.out.println("Patient not found.");
        }
    }

    // ================= DOCTOR OPERATIONS =================

    static void addDoctor() throws SQLException {

        System.out.println("\n--- Add Doctor ---");

        System.out.print("Enter doctor name: ");
        String name = sc.nextLine();

        System.out.print("Enter specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        if (name.trim().isEmpty() || specialization.trim().isEmpty()
                || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Enter valid doctor details.");
        }

        Doctor d = new Doctor(0, name, specialization, phone);

        if (doctorDAO.addDoctor(d)) {
            System.out.println("Doctor added successfully!");
        } else {
            System.out.println("Doctor could not be added.");
        }
    }

    static void viewAllDoctors() throws SQLException {

        System.out.println("\n--- All Doctors ---");

        List<Doctor> doctors = doctorDAO.getAllDoctors();

        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
        } else {
            for (Doctor d : doctors) {
                System.out.println("--------------------------------");
                System.out.println("Doctor ID      : " + d.getDoctorId());
                System.out.println("Name           : " + d.getName());
                System.out.println("Specialization : " + d.getSpecialization());
                System.out.println("Phone          : " + d.getPhone());
            }
        }
    }

    static void searchDoctorById() throws SQLException {

        System.out.print("Enter doctor ID: ");
        int id = Integer.parseInt(sc.nextLine());

        Doctor d = doctorDAO.getDoctorById(id);

        if (d == null) {
            System.out.println("Doctor not found.");
        } else {
            System.out.println("Doctor ID      : " + d.getDoctorId());
            System.out.println("Name           : " + d.getName());
            System.out.println("Specialization : " + d.getSpecialization());
            System.out.println("Phone          : " + d.getPhone());
        }
    }

    static void searchDoctorBySpecialization() throws SQLException {

        System.out.print("Enter specialization: ");
        String specialization = sc.nextLine();

        List<Doctor> doctors =
                doctorDAO.searchDoctorBySpecialization(specialization);

        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
        } else {
            for (Doctor d : doctors) {
                System.out.println("ID: " + d.getDoctorId()
                        + " | Name: " + d.getName()
                        + " | Specialization: " + d.getSpecialization()
                        + " | Phone: " + d.getPhone());
            }
        }
    }

    static void updateDoctor() throws SQLException {

        System.out.print("Enter doctor ID to update: ");
        int id = Integer.parseInt(sc.nextLine());

        Doctor existing = doctorDAO.getDoctorById(id);

        if (existing == null) {
            System.out.println("Doctor not found.");
            return;
        }

        System.out.print("Enter new name: ");
        String name = sc.nextLine();

        System.out.print("Enter new specialization: ");
        String specialization = sc.nextLine();

        System.out.print("Enter new phone number: ");
        String phone = sc.nextLine();

        if (name.trim().isEmpty() || specialization.trim().isEmpty()
                || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Enter valid doctor details.");
        }

        Doctor d = new Doctor(id, name, specialization, phone);

        if (doctorDAO.updateDoctor(d)) {
            System.out.println("Doctor updated successfully!");
        } else {
            System.out.println("Doctor could not be updated.");
        }
    }

    static void deleteDoctor() throws SQLException {

        System.out.print("Enter doctor ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        if (doctorDAO.deleteDoctor(id)) {
            System.out.println("Doctor deleted successfully!");
        } else {
            System.out.println("Doctor not found.");
        }
    }

    // ================= APPOINTMENT OPERATIONS =================

    static void bookAppointment() throws SQLException {

        System.out.println("\n--- Book Appointment ---");

        System.out.print("Enter patient ID: ");
        int patientId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter doctor ID: ");
        int doctorId = Integer.parseInt(sc.nextLine());

        System.out.print("Enter appointment date (YYYY-MM-DD): ");
        LocalDate date = LocalDate.parse(sc.nextLine());

        System.out.print("Enter appointment time (HH:MM): ");
        LocalTime time = LocalTime.parse(sc.nextLine());

        if (date.isBefore(LocalDate.now())
                || (date.equals(LocalDate.now()) && !time.isAfter(LocalTime.now()))) {
            throw new IllegalArgumentException("Appointment must be in the future.");
        }

        Appointment a = new Appointment(
                0, patientId, doctorId, date, time, "Scheduled"
        );

        if (appointmentDAO.bookAppointment(a)) {
            System.out.println("Appointment booked successfully!");
        } else {
            System.out.println("Appointment could not be booked.");
        }
    }

    static void viewAllAppointments() throws SQLException {

        System.out.println("\n--- All Appointments ---");

        List<String> appointments = appointmentDAO.getAllAppointments();

        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
        } else {
            for (String appointment : appointments) {
                System.out.println(appointment);
            }
        }
    }

    static void updateAppointmentStatus() throws SQLException {

        System.out.print("Enter appointment ID: ");
        int id = Integer.parseInt(sc.nextLine());

        System.out.println("1. Scheduled");
        System.out.println("2. Completed");
        System.out.println("3. Cancelled");

        System.out.print("Select status: ");
        int statusChoice = Integer.parseInt(sc.nextLine());

        String status;

        switch (statusChoice) {
            case 1:
                status = "Scheduled";
                break;
            case 2:
                status = "Completed";
                break;
            case 3:
                status = "Cancelled";
                break;
            default:
                throw new IllegalArgumentException("Invalid status choice.");
        }

        if (appointmentDAO.updateAppointmentStatus(id, status)) {
            System.out.println("Appointment status updated successfully!");
        } else {
            System.out.println("Appointment not found.");
        }
    }

    static void deleteAppointment() throws SQLException {

        System.out.print("Enter appointment ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());

        if (appointmentDAO.deleteAppointment(id)) {
            System.out.println("Appointment deleted successfully!");
        } else {
            System.out.println("Appointment not found.");
        }
    }
}
