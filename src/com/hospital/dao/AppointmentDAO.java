package com.hospital.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;

import com.hospital.model.Appointment;
import com.hospital.util.DBConnection;

public class AppointmentDAO {

    public boolean bookAppointment(Appointment a) throws SQLException {

        String sql = "INSERT INTO appointments "
                   + "(patient_id, doctor_id, appointment_date, appointment_time, status) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, a.getPatientId());
            ps.setInt(2, a.getDoctorId());
            ps.setDate(3, Date.valueOf(a.getAppointmentDate()));
            ps.setTime(4, Time.valueOf(a.getAppointmentTime()));
            ps.setString(5, a.getStatus());

             return ps.executeUpdate() > 0;
        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                throw new SQLException(
                    "This doctor already has an appointment at this date and time.", e
                );
            }

            throw e;
        }
    }

    //VIEW ALL APPOINTMENTS
    public List<String> getAllAppointments() throws SQLException {
    	List<String> appointments = new ArrayList<>();
        String sql = "SELECT a.appointment_id, p.name AS patient_name, "
                + "d.name AS doctor_name, d.specialization, "
                + "a.appointment_date, a.appointment_time, a.status "
                + "FROM appointments a "
                + "JOIN patients p ON a.patient_id = p.patient_id "
                + "JOIN doctors d ON a.doctor_id = d.doctor_id "
                + "ORDER BY a.appointment_date, a.appointment_time";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
            	String appointment =
                        "Appointment ID: " + rs.getInt("appointment_id")
                        + " | Patient: " + rs.getString("patient_name")
                        + " | Doctor: " + rs.getString("doctor_name")
                        + " | Specialization: " + rs.getString("specialization")
                        + " | Date: " + rs.getDate("appointment_date")
                        + " | Time: " + rs.getTime("appointment_time")
                        + " | Status: " + rs.getString("status");

                appointments.add(appointment);
                
            }
        }
        return appointments;
    }

    //UPDATE APPOINTMENT STATUS
    public boolean updateAppointmentStatus(int id, String status) throws SQLException {

        String sql = "UPDATE appointments SET status=? WHERE appointment_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {
                throw new SQLException(
                    "This doctor already has an active appointment at this date and time.", e
                );
            }

            throw e;
        }
    }

    
    //DELETE APPOINTMENT
    public boolean deleteAppointment(int id) throws SQLException {

        String sql = "DELETE FROM appointments WHERE appointment_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }
}