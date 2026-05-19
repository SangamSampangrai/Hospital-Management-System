package com.sangam.dao;

import com.sangam.config.DatabaseConfig;
import com.sangam.model.PatientModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PatientDao {

    // ─── CREATE ────────────────────────────────────────────────
    public boolean addPatient(PatientModel p) {

        String sql = "INSERT INTO patients " +
                "(user_id, registered_by, full_name, dob, gender, blood_group, phone, address) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (p.getUserId() == 0) {
                ps.setNull(1, Types.INTEGER);
            } else {
                ps.setInt(1, p.getUserId());
            }

            ps.setInt(2, p.getRegisteredBy());
            ps.setString(3, p.getFullName());
            ps.setDate(4, p.getDob());
            ps.setString(5, p.getGender());
            ps.setString(6, p.getBloodGroup());
            ps.setString(7, p.getPhone());
            ps.setString(8, p.getAddress());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // ─── GET ALL PATIENTS ──────────────────────────────────────
    public List<PatientModel> getAllPatients() {

        List<PatientModel> list = new ArrayList<>();

        String sql = "SELECT * FROM patients ORDER BY patient_id DESC";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ─── GET PATIENT BY ID ─────────────────────────────────────
    public PatientModel getPatientById(int patientId) {

        String sql = "SELECT * FROM patients WHERE patient_id = ?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // ─── GET PATIENT BY USER ID ────────────────────────────────
    public PatientModel getPatientByUserId(int userId) {

        String sql = "SELECT * FROM patients WHERE user_id = ?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return mapRow(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // ─── SEARCH PATIENT ────────────────────────────────────────
    public List<PatientModel> searchPatients(String keyword) {

        List<PatientModel> list = new ArrayList<>();

        String sql = "SELECT * FROM patients " +
                     "WHERE full_name LIKE ? OR phone LIKE ?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String kw = "%" + keyword + "%";

            ps.setString(1, kw);
            ps.setString(2, kw);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ─── UPDATE PATIENT ────────────────────────────────────────
    public boolean updatePatient(PatientModel p) {

        String sql = "UPDATE patients SET " +
                "full_name=?, dob=?, gender=?, blood_group=?, phone=?, address=? " +
                "WHERE patient_id=?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getFullName());
            ps.setDate(2, p.getDob());
            ps.setString(3, p.getGender());
            ps.setString(4, p.getBloodGroup());
            ps.setString(5, p.getPhone());
            ps.setString(6, p.getAddress());
            ps.setInt(7, p.getPatientId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // ─── DELETE PATIENT ────────────────────────────────────────
    public boolean deletePatient(int patientId) {

        String sql = "DELETE FROM patients WHERE patient_id=?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, patientId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

    // ─── TOTAL PATIENTS ────────────────────────────────────────
    public int getTotalPatients() {

        String sql = "SELECT COUNT(*) FROM patients";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    // ─── MAP RESULTSET TO MODEL ────────────────────────────────
    private PatientModel mapRow(ResultSet rs) throws SQLException {

        PatientModel p = new PatientModel();

        p.setPatientId(rs.getInt("patient_id"));
        p.setUserId(rs.getInt("user_id"));
        p.setRegisteredBy(rs.getInt("registered_by"));
        p.setFullName(rs.getString("full_name"));
        p.setDob(rs.getDate("dob"));
        p.setGender(rs.getString("gender"));
        p.setBloodGroup(rs.getString("blood_group"));
        p.setPhone(rs.getString("phone"));
        p.setAddress(rs.getString("address"));
        p.setCreatedAt(rs.getString("created_at"));

        return p;
    }
}