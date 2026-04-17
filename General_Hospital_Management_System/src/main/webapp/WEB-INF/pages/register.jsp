<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register</title>
    <link rel="stylesheet" type="text/css" href="css/register.css">
</head>
<body>
<% if (request.getAttribute("error") != null) { %>
    <div class="error-message">
        <%= request.getAttribute("error") %>
    </div>
<% } %>
<div class="container">
    <h2>Register</h2>

    <form action="register" method="post">
        
        <label>First Name</label>
        <input type="text" name="firstname" required>

        <label>Last Name</label>
        <input type="text" name="lastname" required>

        <label>Email</label>
        <input type="email" name="gmail" required>

        <label>Password</label>
        <input type="password" name="password" required>

        <button type="submit">Register</button>
    </form>

    <p>Already have an account? <a href="login">Login</a></p>
</div>
<script>
    setTimeout(function(){
        var msg = document.querySelector(".error-message");
        if(msg){
            msg.style.opacity = "0"; // fade out

            setTimeout(() => {
                msg.style.display = "none"; // remove completely
            }, 500);
        }
    }, 4000);
</script>

</body>
</html>