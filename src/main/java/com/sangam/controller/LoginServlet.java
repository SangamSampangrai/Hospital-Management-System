package com.sangam.controller;

import com.sangam.config.DatabaseConfig;
import org.mindrot.jbcrypt.BCrypt;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    // ── GET: show login page ────────────────────────────────────
	private static final long serialVersionUID = 1L;
    @Override
    
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // If already logged in, redirect to their dashboard
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("role") != null) {
            redirectToDashboard((String) session.getAttribute("role"), req, res);
            return;
        }

        req.getRequestDispatcher("/WEB-INF/pages/login.jsp").forward(req, res);
    }

    // ── POST: process login ─────────────────────────────────────
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // ── Basic validation ────────────────────────────────
        if (username == null || username.trim().isEmpty() ||
            password == null || password.isEmpty()) {
            req.setAttribute("error", "Username and password are required.");
            req.getRequestDispatcher("/WEB-INF/pages/login.jsp").forward(req, res);
            return;
        }

        username = username.trim();

        String sql = "SELECT user_id, username, password, role, " +
                     "is_active, must_change_password " +
                     "FROM users WHERE username = ?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {
                    // Username does not exist
                    req.setAttribute("error", "Invalid username or password.");
                    req.getRequestDispatcher("/WEB-INF/pages/login.jsp")
                       .forward(req, res);
                    return;
                }

                // ── Check account is active ─────────────────
                int isActive = rs.getInt("is_active");
                if (isActive == 0) {
                    req.setAttribute("error",
                        "Your account has been deactivated. Contact reception.");
                    req.getRequestDispatcher("/WEB-INF/pages/login.jsp")
                       .forward(req, res);
                    return;
                }

                // ── Verify password with BCrypt ─────────────
                String storedHash = rs.getString("password");
                if (!BCrypt.checkpw(password, storedHash)) {
                    req.setAttribute("error", "Invalid username or password.");
                    req.getRequestDispatcher("/WEB-INF/pages/login.jsp")
                       .forward(req, res);
                    return;
                }

                // ── Login success — store in session ────────
                int    userId            = rs.getInt   ("user_id");
                String role              = rs.getString("role");
                System.out.println("LOGIN ROLE = " + role);
                System.out.println("LOGIN USER ID = " + userId);
                int    mustChangePw      = rs.getInt   ("must_change_password");

                // Invalidate old session first (security best practice)
                HttpSession oldSession = req.getSession(false);
                if (oldSession != null) oldSession.invalidate();

                // Create fresh session
                HttpSession session = req.getSession(true);
                session.setAttribute("userId",   userId);
                session.setAttribute("username", username);
                session.setAttribute("role",     role);
                session.setMaxInactiveInterval(30 * 60); // 30 min timeout

                // ── Update last_login timestamp ─────────────
                updateLastLogin(userId);

                // ── Force password change if flagged ────────
                if (mustChangePw == 1) {
                    session.setAttribute("mustChangePassword", true);
                    res.sendRedirect(req.getContextPath() + "/change-password");
                    return;
                }

                // ── Redirect based on role ───────────────────
                redirectToDashboard(role, req, res);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            req.setAttribute("error", "A server error occurred. Please try again.");
            req.getRequestDispatcher("/WEB-INF/pages/login.jsp").forward(req, res);
        }
    }

    // ── Helper: redirect each role to their own dashboard ──────
    private void redirectToDashboard(String role,
                                     HttpServletRequest req,
                                     HttpServletResponse res)
            throws IOException {
        String base = req.getContextPath();
        switch (role) {
            case "admin":
                res.sendRedirect(base + "/admin/dashboard");
                break;
            case "doctor":
                res.sendRedirect(base + "/doctor?action=profile");
                break;
            case "receptionist":
                res.sendRedirect(base + "/patient?action=list");
                break;
            case "patient":
                res.sendRedirect(base + "/patient?action=view&self=true");
                break;
            default:
                res.sendRedirect(base + "/login");
        }
    }

    // ── Helper: update last login time ─────────────────────────
    private void updateLastLogin(int userId) {
        String sql = "UPDATE users SET last_login = NOW() WHERE user_id = ?";
        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace(); // non-critical, don't crash login
        }
    }
}