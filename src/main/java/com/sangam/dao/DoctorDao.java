package com.sangam.dao;

import com.sangam.config.DatabaseConfig;
import com.sangam.model.DoctorModel;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DoctorDao {

    // ───────────────── CREATE ─────────────────
    public boolean addDoctor(DoctorModel d) {

        String sql =
                "INSERT INTO doctors " +
                "(user_id, dept_id, full_name, specialization, phone, email, status) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, d.getUserId());
            ps.setInt(2, d.getDeptId());
            ps.setString(3, d.getFullName());
            ps.setString(4, d.getSpecialization());
            ps.setString(5, d.getPhone());
            ps.setString(6, d.getEmail());
            ps.setString(7,
                    d.getStatus() != null
                            ? d.getStatus()
                            : "active");

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    // ───────────────── READ ALL ─────────────────
    public List<DoctorModel> getAllDoctors() {

        List<DoctorModel> list = new ArrayList<>();

        String sql =
                "SELECT d.*, dep.dept_name " +
                "FROM doctors d " +
                "JOIN departments dep " +
                "ON d.dept_id = dep.dept_id " +
                "ORDER BY d.full_name ASC";

        try (Connection con = DatabaseConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                list.add(mapRow(rs));
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }

    // ───────────────── ACTIVE DOCTORS ─────────────────
    public List<DoctorModel> getActiveDoctors() {

        List<DoctorModel> list = new ArrayList<>();

        String sql =
                "SELECT d.*, dep.dept_name " +
                "FROM doctors d " +
                "JOIN departments dep " +
                "ON d.dept_id = dep.dept_id " +
                "WHERE d.status='active' " +
                "ORDER BY d.full_name ASC";

        try (Connection con = DatabaseConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                list.add(mapRow(rs));
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }

    // ───────────────── GET BY ID ─────────────────
    public DoctorModel getDoctorById(int doctorId) {

        String sql =
                "SELECT d.*, dep.dept_name " +
                "FROM doctors d " +
                "JOIN departments dep " +
                "ON d.dept_id = dep.dept_id " +
                "WHERE d.doctor_id = ?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, doctorId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return mapRow(rs);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }

    // ───────────────── GET BY USER ID ─────────────────
    public DoctorModel getDoctorByUserId(int userId) {

        String sql =
                "SELECT d.*, dep.dept_name " +
                "FROM doctors d " +
                "JOIN departments dep " +
                "ON d.dept_id = dep.dept_id " +
                "WHERE d.user_id = ?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            System.out.println(
                    "Searching doctor for user_id = " + userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("Doctor Found");

                return mapRow(rs);
            }

            System.out.println("Doctor NOT Found");

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return null;
    }

    // ───────────────── GET BY DEPARTMENT ─────────────────
    public List<DoctorModel> getDoctorsByDept(int deptId) {

        List<DoctorModel> list = new ArrayList<>();

        String sql =
                "SELECT d.*, dep.dept_name " +
                "FROM doctors d " +
                "JOIN departments dep " +
                "ON d.dept_id = dep.dept_id " +
                "WHERE d.dept_id = ? " +
                "AND d.status='active'";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, deptId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                list.add(mapRow(rs));
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return list;
    }

    // ───────────────── UPDATE ─────────────────
    public boolean updateDoctor(DoctorModel d) {

        String sql =
                "UPDATE doctors SET " +
                "dept_id=?, " +
                "full_name=?, " +
                "specialization=?, " +
                "phone=?, " +
                "email=?, " +
                "status=? " +
                "WHERE doctor_id=?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, d.getDeptId());
            ps.setString(2, d.getFullName());
            ps.setString(3, d.getSpecialization());
            ps.setString(4, d.getPhone());
            ps.setString(5, d.getEmail());
            ps.setString(6, d.getStatus());
            ps.setInt(7, d.getDoctorId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    // ───────────────── TOGGLE STATUS ─────────────────
    public boolean toggleStatus(int doctorId,
                                String status) {

        String sql =
                "UPDATE doctors " +
                "SET status=? " +
                "WHERE doctor_id=?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, status);
            ps.setInt(2, doctorId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    // ───────────────── DELETE ─────────────────
    public boolean deleteDoctor(int doctorId) {

        String sql =
                "DELETE FROM doctors WHERE doctor_id=?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, doctorId);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();
            return false;
        }
    }

    // ───────────────── TOTAL DOCTORS ─────────────────
    public int getTotalDoctors() {

        String sql =
                "SELECT COUNT(*) " +
                "FROM doctors " +
                "WHERE status='active'";

        try (Connection con = DatabaseConfig.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {

                return rs.getInt(1);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return 0;
    }

    // ───────────────── MAP RESULTSET ─────────────────
    private DoctorModel mapRow(ResultSet rs)
            throws SQLException {

        DoctorModel d = new DoctorModel();

        d.setDoctorId(
                rs.getInt("doctor_id"));

        d.setUserId(
                rs.getInt("user_id"));

        d.setDeptId(
                rs.getInt("dept_id"));

        d.setFullName(
                rs.getString("full_name"));

        d.setSpecialization(
                rs.getString("specialization"));

        d.setPhone(
                rs.getString("phone"));

        d.setEmail(
                rs.getString("email"));

        d.setStatus(
                rs.getString("status"));

        d.setDeptName(
                rs.getString("dept_name"));

        return d;
    }
}