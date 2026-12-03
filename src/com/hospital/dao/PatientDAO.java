package com.hospital.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.hospital.model.Patient;
import com.hospital.util.DBConnection;

public class PatientDAO {

    // CREATE - Add patient
    public boolean addPatient(Patient patient) throws SQLException {

        String sql = "INSERT INTO patients (name, age, gender, phone) VALUES (?, ?, ?, ?)";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, patient.getName());
            statement.setInt(2, patient.getAge());
            statement.setString(3, patient.getGender());
            statement.setString(4, patient.getPhone());

            return statement.executeUpdate() > 0;

        }
    }


    // READ - View all patients
    public List<Patient> getAllPatients() throws SQLException {

        List<Patient> patients = new ArrayList<>();

        String sql = "SELECT * FROM patients";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {

                Patient patient = new Patient();

                patient.setPatientId(resultSet.getInt("patient_id"));
                patient.setName(resultSet.getString("name"));
                patient.setAge(resultSet.getInt("age"));
                patient.setGender(resultSet.getString("gender"));
                patient.setPhone(resultSet.getString("phone"));

                patients.add(patient);
            }

        } 
        return patients;
    }

    // SEARCH - Search patient by ID
    public Patient getPatientById(int patientId) throws SQLException {

        String sql = "SELECT * FROM patients WHERE patient_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, patientId);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (resultSet.next()) {

                    Patient patient = new Patient();

                    patient.setPatientId(resultSet.getInt("patient_id"));
                    patient.setName(resultSet.getString("name"));
                    patient.setAge(resultSet.getInt("age"));
                    patient.setGender(resultSet.getString("gender"));
                    patient.setPhone(resultSet.getString("phone"));

                    return patient;
                }
            }
        }

        return null;
    }
    
    // SEARCH - Search patient by name
    public List<Patient> searchPatientByName(String name) throws SQLException {

        List<Patient> patients = new ArrayList<>();

        String sql = "SELECT * FROM patients WHERE name LIKE ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, "%" + name + "%");

            try (ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {

                    Patient patient = new Patient();

                    patient.setPatientId(resultSet.getInt("patient_id"));
                    patient.setName(resultSet.getString("name"));
                    patient.setAge(resultSet.getInt("age"));
                    patient.setGender(resultSet.getString("gender"));
                    patient.setPhone(resultSet.getString("phone"));

                    patients.add(patient);
                }
            }
        }

        return patients;
    }
    
    // UPDATE - Update patient
    public boolean updatePatient(Patient patient) throws SQLException {

        String sql = "UPDATE patients SET name = ?, age = ?, gender = ?, phone = ? "
                   + "WHERE patient_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setString(1, patient.getName());
            statement.setInt(2, patient.getAge());
            statement.setString(3, patient.getGender());
            statement.setString(4, patient.getPhone());
            statement.setInt(5, patient.getPatientId());

            return statement.executeUpdate() > 0;
        } 
    }


    // DELETE - Delete patient
    public boolean deletePatient(int patientId) throws SQLException {

        String sql = "DELETE FROM patients WHERE patient_id = ?";

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, patientId);

            return statement.executeUpdate() > 0;
        } 
    }
}
