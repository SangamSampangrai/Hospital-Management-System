package com.sangam.controller;

import com.sangam.config.DatabaseConfig;
import org.mindrot.jbcrypt.BCrypt;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.*;

@WebServlet("/forget-password")
public class ForgetpasswordServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // ─────────────────────────────────────────────
    // GET → Show step 1 page
    // ─────────────────────────────────────────────
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session != null) {
            session.removeAttribute("fp_userId");
            session.removeAttribute("fp_question");
            session.removeAttribute("fp_username");
            session.removeAttribute("fp_verified");
        }

        req.setAttribute("step", 1);

        req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
           .forward(req, res);
    }

    // ─────────────────────────────────────────────
    // POST → Handle all 3 steps
    // ─────────────────────────────────────────────
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String step = req.getParameter("step");

        switch (step != null ? step : "1") {

            case "1":
                handleStep1(req, res);
                break;

            case "2":
                handleStep2(req, res);
                break;

            case "3":
                handleStep3(req, res);
                break;

            default:
                res.sendRedirect(req.getContextPath() + "/forget-password");
        }
    }

    // ═════════════════════════════════════════════
    // STEP 1 → Username
    // ═════════════════════════════════════════════
    private void handleStep1(HttpServletRequest req,
                             HttpServletResponse res)
            throws ServletException, IOException {

        String username = req.getParameter("username");

        if (username == null || username.trim().isEmpty()) {

            req.setAttribute("step", 1);
            req.setAttribute("error",
                    "Please enter your username.");

            req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
               .forward(req, res);

            return;
        }

        username = username.trim();

        String sql =
                "SELECT user_id, security_question, is_active " +
                "FROM users WHERE username = ?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {

                    req.setAttribute("step", 1);

                    req.setAttribute("error",
                            "Username not found.");

                    req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
                       .forward(req, res);

                    return;
                }

                if (rs.getInt("is_active") == 0) {

                    req.setAttribute("step", 1);

                    req.setAttribute("error",
                            "Account is deactivated.");

                    req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
                       .forward(req, res);

                    return;
                }

                int userId = rs.getInt("user_id");

                String question =
                        rs.getString("security_question");

                if (question == null ||
                        question.trim().isEmpty()) {

                    req.setAttribute("step", 1);

                    req.setAttribute("error",
                            "No security question set.");

                    req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
                       .forward(req, res);

                    return;
                }

                HttpSession session =
                        req.getSession(true);

                session.setAttribute("fp_userId", userId);
                session.setAttribute("fp_question", question);
                session.setAttribute("fp_username", username);

                req.setAttribute("step", 2);
                req.setAttribute("question", question);
                req.setAttribute("username", username);

                req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
                   .forward(req, res);
            }

        } catch (SQLException e) {

            e.printStackTrace();

            req.setAttribute("step", 1);

            req.setAttribute("error",
                    "Server error occurred.");

            req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
               .forward(req, res);
        }
    }

    // ═════════════════════════════════════════════
    // STEP 2 → Verify Security Answer
    // ═════════════════════════════════════════════
    private void handleStep2(HttpServletRequest req,
                             HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session =
                req.getSession(false);

        if (session == null ||
                session.getAttribute("fp_userId") == null) {

            res.sendRedirect(
                    req.getContextPath() + "/forget-password");

            return;
        }

        String answer =
                req.getParameter("securityAnswer");

        int userId =
                (int) session.getAttribute("fp_userId");

        String question =
                (String) session.getAttribute("fp_question");

        String username =
                (String) session.getAttribute("fp_username");

        if (answer == null ||
                answer.trim().isEmpty()) {

            req.setAttribute("step", 2);
            req.setAttribute("question", question);
            req.setAttribute("username", username);

            req.setAttribute("error",
                    "Please enter security answer.");

            req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
               .forward(req, res);

            return;
        }

        String sql =
                "SELECT security_answer " +
                "FROM users WHERE user_id = ?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {

                if (!rs.next()) {

                    res.sendRedirect(
                            req.getContextPath() + "/forget-password");

                    return;
                }

                String storedHash =
                        rs.getString("security_answer");

                boolean correct =
                        BCrypt.checkpw(
                                answer.trim().toLowerCase(),
                                storedHash
                        );

                if (!correct) {

                    req.setAttribute("step", 2);
                    req.setAttribute("question", question);
                    req.setAttribute("username", username);

                    req.setAttribute("error",
                            "Incorrect security answer.");

                    req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
                       .forward(req, res);

                    return;
                }

                session.setAttribute(
                        "fp_verified", true);

                req.setAttribute("step", 3);

                req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
                   .forward(req, res);
            }

        } catch (SQLException e) {

            e.printStackTrace();

            req.setAttribute("step", 2);

            req.setAttribute("error",
                    "Server error occurred.");

            req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
               .forward(req, res);
        }
    }

    // ═════════════════════════════════════════════
    // STEP 3 → Reset Password
    // ═════════════════════════════════════════════
    private void handleStep3(HttpServletRequest req,
                             HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session =
                req.getSession(false);

        if (session == null ||
                session.getAttribute("fp_userId") == null ||
                !Boolean.TRUE.equals(
                        session.getAttribute("fp_verified"))) {

            res.sendRedirect(
                    req.getContextPath() + "/forget-password");

            return;
        }

        String newPassword =
                req.getParameter("newPassword");

        String confirmPassword =
                req.getParameter("confirmPassword");

        int userId =
                (int) session.getAttribute("fp_userId");

        if (newPassword == null ||
                newPassword.length() < 6) {

            req.setAttribute("step", 3);

            req.setAttribute("error",
                    "Password must be at least 6 characters.");

            req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
               .forward(req, res);

            return;
        }

        if (!newPassword.equals(confirmPassword)) {

            req.setAttribute("step", 3);

            req.setAttribute("error",
                    "Passwords do not match.");

            req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
               .forward(req, res);

            return;
        }

        String hashed =
                BCrypt.hashpw(
                        newPassword,
                        BCrypt.gensalt()
                );

        String sql =
                "UPDATE users " +
                "SET password = ?, " +
                "must_change_password = 0 " +
                "WHERE user_id = ?";

        try (Connection con = DatabaseConfig.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, hashed);
            ps.setInt(2, userId);

            int rows = ps.executeUpdate();

            if (rows > 0) {

                session.removeAttribute("fp_userId");
                session.removeAttribute("fp_question");
                session.removeAttribute("fp_username");
                session.removeAttribute("fp_verified");

                session.setAttribute(
                        "successMsg",
                        "Password reset successful.");

                res.sendRedirect(
                        req.getContextPath() + "/login");

            } else {

                req.setAttribute("step", 3);

                req.setAttribute("error",
                        "Failed to reset password.");

                req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
                   .forward(req, res);
            }

        } catch (SQLException e) {

            e.printStackTrace();

            req.setAttribute("step", 3);

            req.setAttribute("error",
                    "Server error occurred.");

            req.getRequestDispatcher("/WEB-INF/pages/forgetPassword.jsp")
               .forward(req, res);
        }
    }
}