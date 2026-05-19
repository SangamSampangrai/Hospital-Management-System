<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>

<link rel="stylesheet"
href="<%= request.getContextPath() %>/css/register.css">

<link rel="preconnect" href="https://fonts.googleapis.com">
<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600&display=swap" rel="stylesheet">

</head>

<body>

<header class="topbar">

    <div class="logo-section">

        <img src="<%= request.getContextPath() %>/images/logo.png"
             class="logo">

        <span>SAMPANG HOSPITAL</span>

    </div>

    <div class="language">
        English ▼
    </div>

</header>

<div class="main-container">

    <div class="register-card">

        <h1>Create Account</h1>

        <% if(request.getAttribute("error") != null){ %>

            <div class="error-msg">
                <%= request.getAttribute("error") %>
            </div>

        <% } %>

        <% if(request.getAttribute("success") != null){ %>

            <div class="success-msg">
                <%= request.getAttribute("success") %>
            </div>

        <% } %>

        <form action="<%= request.getContextPath() %>/register"
              method="post">

            <input type="text"
                   name="fullName"
                   placeholder="Full Name *"
                   class="input-field"
                   required>

          <input type="email"
       name="username"
       placeholder="Gmail"
       pattern="^[A-Za-z0-9._%+-]+@gmail\.com$"
       title="Enter valid Gmail address"
       class="input-field"
       required>

<input type="date"
       name="dob"
       class="input-field">

            <input type="password"
                   name="password"
                   placeholder="Password *"
                   class="input-field"
                   required>

            <input type="text"
                   name="phone"
                   placeholder="Phone Number *"
                   class="input-field"
                   required>

            <div class="row">

                <select name="gender"
                        class="input-field"
                        required>

                    <option value="">Gender</option>
                    <option value="male">Male</option>
                    <option value="female">Female</option>
                    <option value="other">Other</option>

                </select>
              
            </div>

            <input type="text"
                   name="bloodGroup"
                   placeholder="Blood Group"
                   class="input-field">

            <textarea name="address"
                      placeholder="Address"
                      class="textarea-field"></textarea>

            <button type="submit"
                    class="register-btn">

                REGISTER

            </button>

        </form>

        <div class="bottom-link">

            <a href="<%= request.getContextPath() %>/login">
                Already have an account?
            </a>

        </div>

    </div>

</div>

<script src="<%= request.getContextPath() %>/js/register.js"></script>

</body>
</html>