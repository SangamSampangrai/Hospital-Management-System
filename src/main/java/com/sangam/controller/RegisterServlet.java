package com.sangam.controller;

import com.sangam.config.DatabaseConfig;
import org.mindrot.jbcrypt.BCrypt;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
    // GET — show registration form
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);
    }

    // POST — handle registration
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String fullName = req.getParameter("fullName");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String phone = req.getParameter("phone");
        String gender = req.getParameter("gender");
        String dob = req.getParameter("dob");
        String bloodGroup = req.getParameter("bloodGroup");
        String address = req.getParameter("address");

        // Null safety + trim
        fullName = (fullName != null) ? fullName.trim() : "";
        username = (username != null) ? username.trim() : "";
        phone = (phone != null) ? phone.trim() : "";

        // ── Validation ─────────────────────────────
        if (fullName.isEmpty() || username.isEmpty() ||
            password == null || password.isEmpty() ||
            phone.isEmpty()) {

            req.setAttribute("error", "All required fields must be filled.");
            req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);
            return;
        }

        if (password.length() < 6) {
            req.setAttribute("error", "Password must be at least 6 characters.");
            req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);
            return;
        }
        if (!username.endsWith("@gmail.com")) {

            req.setAttribute("error",
                    "Email must be a Gmail address.");

            req.getRequestDispatcher("/WEB-INF/pages/register.jsp")
               .forward(req, res);

            return;
        }

        // username check
        if (usernameExists(username)) {
            req.setAttribute("error", "Username already taken.");
            req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);
            return;
        }

        String hashedPassword = BCrypt.hashpw(password, BCrypt.gensalt());

        Connection con = null;

        try {
            con = DatabaseConfig.getConnection();
            con.setAutoCommit(false);

            int newUserId = 0;

            // ── Step 1: Insert into users ─────────────
            String userSql = "INSERT INTO users (username, password, role) VALUES (?, ?, 'patient')";

            try (PreparedStatement userPs = con.prepareStatement(userSql, Statement.RETURN_GENERATED_KEYS)) {

                userPs.setString(1, username);
                userPs.setString(2, hashedPassword);

                userPs.executeUpdate();

                try (ResultSet keys = userPs.getGeneratedKeys()) {
                    if (keys.next()) {
                        newUserId = keys.getInt(1);
                    }
                }
            }

            // ── Step 2: Insert into patients ──────────
            String patSql = "INSERT INTO patients " +
                    "(user_id, registered_by, full_name, dob, gender, blood_group, phone, address) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            try (PreparedStatement patPs = con.prepareStatement(patSql)) {

                patPs.setInt(1, newUserId);
                patPs.setInt(2, newUserId);
                patPs.setString(3, fullName);

                if (dob != null && !dob.isEmpty()) {
                    patPs.setDate(4, Date.valueOf(dob));
                } else {
                    patPs.setNull(4, Types.DATE);
                }

                patPs.setString(5, gender);
                patPs.setString(6, bloodGroup);
                patPs.setString(7, phone);
                patPs.setString(8, address);

                patPs.executeUpdate();
            }

            con.commit();

            req.setAttribute("success",
                    "Registration Successful!");

            req.getRequestDispatcher("/WEB-INF/pages/register.jsp")
               .forward(req, res);

        } catch (SQLException e) {

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException ignored) {}
            }

            e.printStackTrace();

            req.setAttribute("error", "Registration failed. Please try again.");
            req.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(req, res);

        } finally {
            if (con != null) {
                try {
                    con.setAutoCommit(true);
                    con.close();
                } catch (SQLException ignored) {}
            }
        }
    }

    // ── Check username exists ─────────────────────
    private boolean usernameExists(String username) {
        String sql = "SELECT 1 FROM users WHERE username = ?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}