<%@ page contentType="text/html; charset=UTF-8" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Forget Password - Hospital Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/forgetPassword.css">
</head>
<body>
    <!-- TOP BAR -->
    <div class="topbar">
        <div class="logo-section">
            <span>🏥</span>
            <span>HMS</span>
        </div>
        <div class="language">English</div>
    </div>

    <!-- MAIN CONTAINER -->
    <div class="main-container">
        <div class="forget-card">
            <h1>Reset Password</h1>

            <!-- ERROR MESSAGE -->
            <c:if test="${not empty error}">
                <div class="error-msg">${error}</div>
            </c:if>

            <!-- STEP 1: USERNAME -->
            <c:if test="${step == 1}">
                <form method="post" action="${pageContext.request.contextPath}/forget-password">
                    <input type="hidden" name="step" value="1">
                    
                    <p class="step-desc">Step 1 of 3: Enter your username</p>
                    
                    <input type="text" name="username" placeholder="Enter your username" 
                           class="input-field" required autofocus>
                    
                    <button type="submit" class="btn-primary">Next</button>
                </form>

                <div class="back-link">
                    <a href="${pageContext.request.contextPath}/login">Back to Login</a>
                </div>
            </c:if>

            <!-- STEP 2: SECURITY QUESTION -->
            <c:if test="${step == 2}">
                <form method="post" action="${pageContext.request.contextPath}/forget-password">
                    <input type="hidden" name="step" value="2">
                    
                    <p class="step-desc">Step 2 of 3: Answer your security question</p>
                    
                    <div class="question-box">
                        <strong>Question:</strong>
                        <p>${question}</p>
                    </div>
                    
                    <input type="text" name="securityAnswer" placeholder="Your answer" 
                           class="input-field" required autofocus>
                    
                    <button type="submit" class="btn-primary">Verify</button>
                </form>

                <div class="back-link">
                    <a href="${pageContext.request.contextPath}/forget-password">Start Over</a>
                </div>
            </c:if>

            <!-- STEP 3: NEW PASSWORD -->
            <c:if test="${step == 3}">
                <form method="post" action="${pageContext.request.contextPath}/forget-password">
                    <input type="hidden" name="step" value="3">
                    
                    <p class="step-desc">Step 3 of 3: Create a new password</p>
                    
                    <input type="password" name="newPassword" placeholder="New password (min 6 chars)" 
                           class="input-field" required autofocus>
                    
                    <input type="password" name="confirmPassword" placeholder="Confirm password" 
                           class="input-field" required>
                    
                    <button type="submit" class="btn-primary">Reset Password</button>
                </form>

                <div class="back-link">
                    <a href="${pageContext.request.contextPath}/forget-password">Start Over</a>
                </div>
            </c:if>

        </div>
    </div>

</body>
</html>
