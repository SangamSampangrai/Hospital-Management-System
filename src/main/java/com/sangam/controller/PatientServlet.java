package com.sangam.controller;

import com.sangam.dao.PatientDao;
import com.sangam.model.PatientModel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet("/patient")
public class PatientServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final PatientDao patientDao = new PatientDao();

    // ───────────────── GET ─────────────────
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if (action == null) {
            action = "list";
        }

        HttpSession session = req.getSession(false);

        if (session == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String role = (String) session.getAttribute("role");

        if (role == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        switch (action) {

            // ─── LIST ─────────────────
            case "list":

                List<PatientModel> patients = patientDao.getAllPatients();

                req.setAttribute("patients", patients);
                req.setAttribute("totalPatients",
                        patientDao.getTotalPatients());

                req.getRequestDispatcher(
                        "/WEB-INF/pages/receptionistDashboard.jsp")
                        .forward(req, res);

                break;

            // ─── VIEW ─────────────────
            case "view":

                // Patient viewing own profile
                if ("true".equals(req.getParameter("self"))) {

                    Integer userId =
                            (Integer) session.getAttribute("userId");

                    if (userId == null) {
                        res.sendRedirect(req.getContextPath() + "/login");
                        return;
                    }

                    PatientModel patient =
                            patientDao.getPatientByUserId(userId);

                    if (patient == null) {

                        req.setAttribute("error",
                                "Patient profile not found.");

                        req.getRequestDispatcher(
                                "/WEB-INF/pages/login.jsp")
                                .forward(req, res);

                        return;
                    }

                    req.setAttribute("patient", patient);

                    req.getRequestDispatcher(
                            "/WEB-INF/pages/patientDashboard.jsp")
                            .forward(req, res);

                    return;
                }

                // Admin view patient
                int patientId =
                        Integer.parseInt(req.getParameter("id"));

                PatientModel patient =
                        patientDao.getPatientById(patientId);

                req.setAttribute("patient", patient);

                req.getRequestDispatcher(
                        "/WEB-INF/pages/patientDashboard.jsp")
                        .forward(req, res);

                break;

            // ─── EDIT ─────────────────
            case "edit":

                int editId =
                        Integer.parseInt(req.getParameter("id"));

                PatientModel editPatient =
                        patientDao.getPatientById(editId);

                req.setAttribute("patient", editPatient);

                req.getRequestDispatcher(
                        "/WEB-INF/pages/register.jsp")
                        .forward(req, res);

                break;

            // ─── DELETE ─────────────────
            case "delete":

                if (!"admin".equals(role)) {
                    res.sendRedirect(
                            req.getContextPath()
                                    + "/patient?action=list");
                    return;
                }

                int deleteId =
                        Integer.parseInt(req.getParameter("id"));

                patientDao.deletePatient(deleteId);

                res.sendRedirect(
                        req.getContextPath()
                                + "/patient?action=list");

                break;

            // ─── SEARCH ─────────────────
            case "search":

                String keyword = req.getParameter("q");

                List<PatientModel> results =
                        patientDao.searchPatients(keyword);

                req.setAttribute("patients", results);

                req.getRequestDispatcher(
                        "/WEB-INF/pages/receptionistDashboard.jsp")
                        .forward(req, res);

                break;

            default:

                res.sendRedirect(
                        req.getContextPath()
                                + "/patient?action=list");
        }
    }

    // ───────────────── POST ─────────────────
    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String action = req.getParameter("action");

        if ("add".equals(action)) {

            handleAdd(req, res);

        } else if ("update".equals(action)) {

            handleUpdate(req, res);

        } else {

            res.sendRedirect(
                    req.getContextPath()
                            + "/patient?action=list");
        }
    }

    // ───────────────── ADD ─────────────────
    private void handleAdd(HttpServletRequest req,
                           HttpServletResponse res)
            throws ServletException, IOException {

        PatientModel p = new PatientModel();

        p.setFullName(req.getParameter("fullName"));
        p.setPhone(req.getParameter("phone"));
        p.setGender(req.getParameter("gender"));
        p.setBloodGroup(req.getParameter("bloodGroup"));
        p.setAddress(req.getParameter("address"));

        String dob = req.getParameter("dob");

        if (dob != null && !dob.isEmpty()) {
            p.setDob(Date.valueOf(dob));
        }

        HttpSession session = req.getSession(false);

        int userId =
                (Integer) session.getAttribute("userId");

        p.setRegisteredBy(userId);

        boolean success = patientDao.addPatient(p);

        if (success) {

            res.sendRedirect(
                    req.getContextPath()
                            + "/patient?action=list");

        } else {

            req.setAttribute("error",
                    "Failed to add patient");

            req.getRequestDispatcher(
                    "/WEB-INF/pages/register.jsp")
                    .forward(req, res);
        }
    }

    // ───────────────── UPDATE ─────────────────
    private void handleUpdate(HttpServletRequest req,
                              HttpServletResponse res)
            throws ServletException, IOException {

        PatientModel p = new PatientModel();

        p.setPatientId(
                Integer.parseInt(req.getParameter("patientId")));

        p.setFullName(req.getParameter("fullName"));
        p.setPhone(req.getParameter("phone"));
        p.setGender(req.getParameter("gender"));
        p.setBloodGroup(req.getParameter("bloodGroup"));
        p.setAddress(req.getParameter("address"));

        String dob = req.getParameter("dob");

        if (dob != null && !dob.isEmpty()) {
            p.setDob(Date.valueOf(dob));
        }

        boolean success = patientDao.updatePatient(p);

        if (success) {

            res.sendRedirect(
                    req.getContextPath()
                            + "/patient?action=list");

        } else {

            req.setAttribute("error",
                    "Update failed");

            req.getRequestDispatcher(
                    "/WEB-INF/pages/register.jsp")
                    .forward(req, res);
        }
    }
}