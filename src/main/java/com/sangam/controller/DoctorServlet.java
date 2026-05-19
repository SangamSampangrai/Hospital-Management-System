package com.sangam.controller;

import com.sangam.dao.DoctorDao;
import com.sangam.model.DoctorModel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

@WebServlet("/doctor")
public class DoctorServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final DoctorDao doctorDao = new DoctorDao();

    // ───────────────── GET ─────────────────
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String action = req.getParameter("action");

        if (action == null) {
            action = "profile";
        }

        HttpSession session = req.getSession(false);

        // CHECK SESSION
        if (session == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String role = (String) session.getAttribute("role");

        // CHECK ROLE
        if (role == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        switch (action) {

            // ───── ADMIN: LIST ALL DOCTORS ─────
            case "list":

                if (!"admin".equals(role)) {
                    res.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }

                List<DoctorModel> doctors = doctorDao.getAllDoctors();

                req.setAttribute("doctors", doctors);
                req.setAttribute("totalDoctors",
                        doctorDao.getTotalDoctors());

                req.getRequestDispatcher(
                        "/WEB-INF/pages/adminDashboard.jsp")
                        .forward(req, res);

                break;

            // ───── ADMIN: EDIT ─────
            case "edit":

                if (!"admin".equals(role)) {
                    res.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }

                int editId =
                        Integer.parseInt(req.getParameter("id"));

                DoctorModel toEdit =
                        doctorDao.getDoctorById(editId);

                req.setAttribute("doctor", toEdit);

                req.getRequestDispatcher(
                        "/WEB-INF/pages/adminDashboard.jsp")
                        .forward(req, res);

                break;

            // ───── ADMIN: DELETE ─────
            case "delete":

                if (!"admin".equals(role)) {
                    res.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }

                int delId =
                        Integer.parseInt(req.getParameter("id"));

                doctorDao.deleteDoctor(delId);

                res.sendRedirect(
                        req.getContextPath()
                                + "/doctor?action=list");

                break;

            // ───── ADMIN: TOGGLE STATUS ─────
            case "toggle":

                if (!"admin".equals(role)) {
                    res.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }

                int toggleId =
                        Integer.parseInt(req.getParameter("id"));

                String newStatus =
                        req.getParameter("status");

                doctorDao.toggleStatus(toggleId, newStatus);

                res.sendRedirect(
                        req.getContextPath()
                                + "/doctor?action=list");

                break;

            // ───── DOCTOR PROFILE ─────
            case "profile":

                Integer userId =
                        (Integer) session.getAttribute("userId");

                if (userId == null) {
                    res.sendRedirect(req.getContextPath() + "/login");
                    return;
                }
                System.out.println("SESSION USER ID = " + userId);

                DoctorModel myProfile =
                        doctorDao.getDoctorByUserId(userId);

                if (myProfile == null) {

                    req.setAttribute(
                            "error",
                            "Doctor profile not found.");

                    req.getRequestDispatcher(
                            "/WEB-INF/pages/login.jsp")
                            .forward(req, res);

                    return;
                }

                req.setAttribute("doctor", myProfile);

                req.getRequestDispatcher(
                        "/WEB-INF/pages/doctorDashboard.jsp")
                        .forward(req, res);

                break;

            // ───── PLACEHOLDER PAGES ─────
            case "appointments":

                req.getRequestDispatcher(
                        "/WEB-INF/pages/doctorAppointments.jsp")
                        .forward(req, res);

                break;

            case "patients":

                req.getRequestDispatcher(
                        "/WEB-INF/pages/doctorPatients.jsp")
                        .forward(req, res);

                break;

            default:

                res.sendRedirect(
                        req.getContextPath()
                                + "/doctor?action=profile");
        }
    }

    // ───────────────── POST ─────────────────
    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        HttpSession session = req.getSession(false);

        if (session == null) {
            res.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        String role = (String) session.getAttribute("role");

        // ONLY ADMIN
        if (!"admin".equals(role)) {
            res.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        String action = req.getParameter("action");

        if ("add".equals(action)) {

            handleAdd(req, res);

        } else if ("update".equals(action)) {

            handleUpdate(req, res);

        } else {

            res.sendRedirect(
                    req.getContextPath()
                            + "/doctor?action=list");
        }
    }

    // ───────────────── ADD ─────────────────
    private void handleAdd(HttpServletRequest req,
                           HttpServletResponse res)
            throws IOException {

        DoctorModel d = new DoctorModel();

        d.setFullName(
                req.getParameter("fullName"));

        d.setSpecialization(
                req.getParameter("specialization"));

        d.setPhone(
                req.getParameter("phone"));

        d.setEmail(
                req.getParameter("email"));

        d.setDeptId(
                Integer.parseInt(
                        req.getParameter("deptId")));

        d.setUserId(
                Integer.parseInt(
                        req.getParameter("userId")));

        d.setStatus("active");

        boolean success = doctorDao.addDoctor(d);

        if (success) {

            req.getSession().setAttribute(
                    "successMsg",
                    "Doctor added successfully!");

        } else {

            req.getSession().setAttribute(
                    "errorMsg",
                    "Failed to add doctor.");
        }

        res.sendRedirect(
                req.getContextPath()
                        + "/doctor?action=list");
    }

    // ───────────────── UPDATE ─────────────────
    private void handleUpdate(HttpServletRequest req,
                              HttpServletResponse res)
            throws IOException {

        DoctorModel d = new DoctorModel();

        d.setDoctorId(
                Integer.parseInt(
                        req.getParameter("doctorId")));

        d.setFullName(
                req.getParameter("fullName"));

        d.setSpecialization(
                req.getParameter("specialization"));

        d.setPhone(
                req.getParameter("phone"));

        d.setEmail(
                req.getParameter("email"));

        d.setDeptId(
                Integer.parseInt(
                        req.getParameter("deptId")));

        d.setStatus(
                req.getParameter("status"));

        boolean success = doctorDao.updateDoctor(d);

        if (success) {

            req.getSession().setAttribute(
                    "successMsg",
                    "Doctor updated successfully!");

        } else {

            req.getSession().setAttribute(
                    "errorMsg",
                    "Update failed.");
        }

        res.sendRedirect(
                req.getContextPath()
                        + "/doctor?action=list");
    }
}