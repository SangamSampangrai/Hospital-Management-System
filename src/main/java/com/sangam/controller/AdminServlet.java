package com.sangam.controller;

import com.sangam.dao.DoctorDao;
import com.sangam.dao.PatientDao;
import com.sangam.model.DoctorModel;
import com.sangam.model.PatientModel;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/admin/dashboard")
public class AdminServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    private final DoctorDao doctorDao = new DoctorDao();
    private final PatientDao patientDao = new PatientDao();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        
        // Check if user is logged in and is admin
        if (session == null || session.getAttribute("role") == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String role = (String) session.getAttribute("role");
        if (!"admin".equals(role)) {
            res.sendError(HttpServletResponse.SC_FORBIDDEN, "Access denied");
            return;
        }

        // Get current time
        SimpleDateFormat sdf = new SimpleDateFormat("MMM dd, yyyy hh:mm a");
        String currentTime = sdf.format(new Date());

        // Fetch statistics
        List<DoctorModel> doctors = doctorDao.getAllDoctors();
        List<PatientModel> patients = patientDao.getAllPatients();
        int totalDoctors = doctorDao.getTotalDoctors();
        int totalPatients = patientDao.getTotalPatients();

        // Set attributes for JSP
        req.setAttribute("doctors", doctors);
        req.setAttribute("patients", patients);
        req.setAttribute("totalDoctors", totalDoctors);
        req.setAttribute("totalPatients", totalPatients);
        req.setAttribute("currentTime", currentTime);
        req.setAttribute("username", session.getAttribute("username"));

        // Forward to admin dashboard
        req.getRequestDispatcher("/WEB-INF/pages/adminDashboard.jsp")
           .forward(req, res);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // Admin actions handled by respective servlets
        // (DoctorServlet, PatientServlet, etc.)
        res.sendRedirect(req.getContextPath() + "/admin/dashboard");
    }
}