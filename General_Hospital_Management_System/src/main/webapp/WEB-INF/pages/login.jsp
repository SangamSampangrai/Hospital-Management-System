<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login</title>
    <link rel="stylesheet" type="text/css" href="css/login.css">
</head>
<body>
<div class = "success_message"> 
 <%
        String success = request.getParameter("success");
        if ("true".equals(success)) {
    %>
        <div class="success-message">
            Registration successful! Please login 
        </div>
    <%
        }
    %>
</div>

<div class="container">

    <h2>Login</h2>

    <form action="login" method="post">
        
        <label>Email</label>
        <input type="email" name="email" required>

        <label>Password</label>
        <input type="password" name="password" required>

        <button type="submit">Login</button>
    </form>

    <div class="links">
         <a href = "register">Register Now</a>
        <a href="forgot-password.jsp">Forgot Password?</a>
    </div>
</div>

<script>
    setTimeout(function() {
        var msg = document.querySelector(".success-message");
        if (msg) {
            msg.style.opacity = "0";
            setTimeout(() => msg.style.display = "none", 500);
        }
    }, 3000);
</script>
</body>
</html>