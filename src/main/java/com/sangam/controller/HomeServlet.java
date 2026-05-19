package com.sangam.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet(value = {"/home"})
public class HomeServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        // If user is already logged in, send them to their dashboard
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("role") != null) {
            String role = (String) session.getAttribute("role");
            switch (role) {
                case "admin":
                    res.sendRedirect(req.getContextPath() + "/admin/dashboard");
                    return;
                case "doctor":
                    res.sendRedirect(req.getContextPath() + "/doctor?action=profile");
                    return;
                case "receptionist":
                    res.sendRedirect(req.getContextPath() + "/patient?action=list");
                    return;
                case "patient":
                    res.sendRedirect(req.getContextPath() + "/patient?action=view&self=true");
                    return;
            }
        }

        // Not logged in — show home page
        req.getRequestDispatcher("/WEB-INF/pages/home.jsp").forward(req, res);
    }
}