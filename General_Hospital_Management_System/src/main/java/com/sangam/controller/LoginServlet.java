package com.sangam.controller;

import com.sangam.dao.PatientDao;
import com.sangam.model.PatientModel;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

/**
 * AuthController handles all authentication-related requests: Login, Registration, and Logout.
 * This satisfies the "Two Controllers" requirement.
 */
@WebServlet({"","/login","/register", "/logout"})
public class LoginServlet extends HttpServlet {
    private final PatientDao userDao = new PatientDao();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        
        // Routing based on servlet path
        if (path.equals("/login") || path.equals("")) {
            request.getRequestDispatcher("/WEB-INF/pages/login.jsp").forward(request, response);
        } else if (path.equals("/register")) {
            request.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(request, response);
        } else if (path.equals("/logout")) {
            handleLogout(request, response);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getServletPath();
        
        if (path.equals("/login")) {
            handleLogin(request, response);
        } else if (path.equals("/register")) {
            handleRegister(request, response);
        }
    }

    /**
     * Logic for user login: validating credentials, setting session, and cookie.
     */
    private void handleLogin(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	
    	String gmail = request.getParameter("gmail");
        String password = request.getParameter("password");

        PatientModel user = userDao.validateUser(gmail, password);

        if (user != null) {
            // Setting session attribute as requested
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            // Setting persistent cookie as requested (e.g., to remember username)
            Cookie userCookie = new Cookie("user_id", String.valueOf(user.getId()));
            userCookie.setMaxAge(60 * 60 * 24); // Persistent for 24 hours
            response.addCookie(userCookie);

            // Redirect to home after successful login
            response.sendRedirect("home");
        } else {
            // Forward back to login page with error message using request attribute
            request.setAttribute("error", "Invalid gmail address or password.");
            request.getRequestDispatcher("/WEB-INF/pages/login.jsp").forward(request, response);
        }
    }

    /**
     * Logic for user registration: creating a new user and saving to DB.
     */
    private void handleRegister(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String gmail = request.getParameter("gmail");
        String password = request.getParameter("password");
        String firstname = request.getParameter("firstname");
        String lastname = request.getParameter("lastname");

        
        PatientModel user = new PatientModel(gmail, password, firstname, lastname);
        boolean isRegistered = userDao.registerUser(user);

        if (isRegistered) {
            // Success: Redirect to login page
            response.sendRedirect("login?success=true");
        } else {
        	
            // Failure: Stay on register page with error
            request.setAttribute("error", "Registration failed. Please try again later.");
            request.getRequestDispatcher("/WEB-INF/pages/register.jsp").forward(request, response);
        }
    }

    /**
     * Logic for user logout: invalidating session and removing cookie.
     */
    private void handleLogout(HttpServletRequest request, HttpServletResponse response) throws IOException {
        HttpSession session = request.getSession(false);
        if (session != null) {
            session.invalidate(); // End the session
        }
        
        // Remove the persistent cookie by setting max age to zero
        Cookie cookie = new Cookie("user_id", "");
        cookie.setMaxAge(0);
        response.addCookie(cookie);

        // Redirect back to login
        response.sendRedirect("login");
    }
}
