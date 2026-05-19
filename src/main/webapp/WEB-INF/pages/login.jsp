<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/css/login.css">

<link rel="preconnect" href="https://fonts.googleapis.com">
<link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600&display=swap" rel="stylesheet">

</head>
<body>

<header class="topbar">

  <div class="logo-section">

    <img src="${pageContext.request.contextPath}/images/logo.png"
         class="logo">

    <span>SAMPANG HOSPITAL</span>

</div>

    <div class="language">
        English ▼
    </div>

</header>

<div class="main-container">

    <div class="login-card">

        <h1>Log in</h1>

       

        

        <form action="<%= request.getContextPath() %>/login" method="post">

            <input type="email"
       name="username"
       placeholder="Email*"
       class="input-field"
       required>
            <div class="password-box">
                <input type="password"
       name="password"
       placeholder="Password*"
       class="input-field"
       required>

            </div>

            <button type="submit" class="login-btn">
                LOG IN 
            </button>

        </form>
        <div class="bottom-links">

    <a href="<%= request.getContextPath() %>/forgot-password">
        Forgot your password?
    </a>

    <a href="<%= request.getContextPath() %>/register">
        Register now
    </a>

</div>

       

            

        </div>

    </div>



</body>
</html>