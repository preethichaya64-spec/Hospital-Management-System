package com.hospital.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.hospital.model.Doctor;
import com.hospital.util.DBConnection;

public class DoctorDAO {

    // ADD DOCTOR
    public boolean addDoctor(Doctor doctor) throws SQLException {

        String sql = "INSERT INTO doctors (name, specialization, phone) VALUES (?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, doctor.getName());
            ps.setString(2, doctor.getSpecialization());
            ps.setString(3, doctor.getPhone());

            return ps.executeUpdate() > 0;

        }
    }


    // GET ALL DOCTORS
    public List<Doctor> getAllDoctors() throws SQLException {

        List<Doctor> doctors = new ArrayList<>();

        String sql = "SELECT * FROM doctors";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Doctor doctor = new Doctor();

                doctor.setDoctorId(rs.getInt("doctor_id"));
                doctor.setName(rs.getString("name"));
                doctor.setSpecialization(rs.getString("specialization"));
                doctor.setPhone(rs.getString("phone"));
                
                doctors.add(doctor);
            }
        } 
        return doctors;
    }

 // SEARCH DOCTOR BY ID
    public Doctor getDoctorById(int doctorId) throws SQLException {

        String sql = "SELECT * FROM doctors WHERE doctor_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, doctorId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Doctor doctor = new Doctor();

                    doctor.setDoctorId(rs.getInt("doctor_id"));
                    doctor.setName(rs.getString("name"));
                    doctor.setSpecialization(rs.getString("specialization"));
                    doctor.setPhone(rs.getString("phone"));

                    return doctor;
                }
            }
        }

        return null;
    }

    
    // SEARCH DOCTOR BY SPECIALIZATION
    public List<Doctor> searchDoctorBySpecialization(String specialization)
            throws SQLException {

        List<Doctor> doctors = new ArrayList<>();

        String sql = "SELECT * FROM doctors WHERE specialization LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + specialization + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Doctor doctor = new Doctor();

                    doctor.setDoctorId(rs.getInt("doctor_id"));
                    doctor.setName(rs.getString("name"));
                    doctor.setSpecialization(rs.getString("specialization"));
                    doctor.setPhone(rs.getString("phone"));

                    doctors.add(doctor);
                }
            }
        }

        return doctors;
    }
    
    
    // UPDATE DOCTOR
    public boolean updateDoctor(Doctor doctor) throws SQLException {

        String sql =
                "UPDATE doctors SET "
                + "name = ?, "
                + "specialization = ?, "
                + "phone = ? "
                + "WHERE doctor_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, doctor.getName());
            ps.setString(2, doctor.getSpecialization());
            ps.setString(3, doctor.getPhone());
            ps.setInt(4, doctor.getDoctorId());

            return ps.executeUpdate() > 0;
        } 
    }


    // DELETE DOCTOR
    public boolean deleteDoctor(int doctorId) throws SQLException {

        String sql =
                "DELETE FROM doctors WHERE doctor_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, doctorId);

            return ps.executeUpdate() > 0;
        }
    }
}