<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Doctor Dashboard - Hospital Management System</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/Dashboard.css">
</head>
<body>
    <!-- SIDEBAR -->
    <div class="sidebar">
        <div class="sidebar-header">
            <span class="logo-icon">🏥</span>
            <span class="logo-text">HMS</span>
        </div>

        <nav class="sidebar-nav">
            <a href="${pageContext.request.contextPath}/doctor?action=profile" class="nav-item active">
                <span class="nav-icon">👤</span>
                <span class="nav-text">My Profile</span>
            </a>
            <a href="${pageContext.request.contextPath}/doctor?action=appointments" class="nav-item">
                <span class="nav-icon">📅</span>
                <span class="nav-text">My Appointments</span>
            </a>
            <a href="${pageContext.request.contextPath}/doctor?action=patients" class="nav-item">
                <span class="nav-icon">👥</span>
                <span class="nav-text">My Patients</span>
            </a>
        </nav>

        <div class="sidebar-footer">
            <div class="user-profile">
                <span class="avatar">D</span>
                <span class="username">${username}</span>
            </div>
            <a href="${pageContext.request.contextPath}/logout" class="logout-btn">Logout</a>
        </div>
    </div>

    <!-- MAIN CONTENT -->
    <div class="main-content">
        <!-- TOP BAR -->
        <div class="topbar">
            <h1 class="page-title">Doctor Dashboard</h1>
            <div class="topbar-right">
                <div class="time">${currentTime}</div>
            </div>
        </div>

        <!-- CONTENT AREA -->
        <div class="content">

            <c:if test="${not empty doctor}">
                <!-- PROFILE SECTION -->
                <div class="profile-section">
                    <div class="profile-header">
                        <div class="profile-avatar">
                        ${doctor.fullName.substring(0,1)}

                        </div>
                        <div class="profile-info">
                            <h2>${doctor.fullName}</h2>
                            <p class="specialization">${doctor.specialization}</p>
                            <p class="department">Department: ${doctor.deptName}</p>
                        </div>
                    </div>

                    <div class="profile-details">
                        <div class="detail-card">
                            <span class="detail-label">Email</span>
                            <span class="detail-value">${doctor.email}</span>
                        </div>
                        <div class="detail-card">
                            <span class="detail-label">Phone</span>
                            <span class="detail-value">${doctor.phone}</span>
                        </div>
                        <div class="detail-card">
                            <span class="detail-label">Status</span>
                            <span class="detail-value">
                                <span class="status-badge ${doctor.status == 'active' ? 'active' : 'inactive'}">
                                    ${doctor.status}
                                </span>
                            </span>
                        </div>
                        <div class="detail-card">
                            <span class="detail-label">Experience</span>
                            <span class="detail-value">5+ Years</span>
                        </div>
                    </div>
                </div>

                <!-- STATS SECTION -->
                <div class="stats-grid">
                    <div class="stat-card">
                        <div class="stat-icon">📋</div>
                        <div class="stat-content">
                            <h3>0</h3>
                            <p>Total Appointments</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">✓</div>
                        <div class="stat-content">
                            <h3>0</h3>
                            <p>Completed Appointments</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">👥</div>
                        <div class="stat-content">
                            <h3>0</h3>
                            <p>Total Patients</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">⭐</div>
                        <div class="stat-content">
                            <h3>4.8</h3>
                            <p>Average Rating</p>
                        </div>
                    </div>
                </div>

                <!-- TODAY'S APPOINTMENTS -->
                <div class="section">
                    <div class="section-header">
                        <h2>Today's Appointments</h2>
                        <span class="badge">0 Scheduled</span>
                    </div>

                    <div class="empty-state">
                        <p>📅 No appointments scheduled for today</p>
                    </div>
                </div>

                <!-- RECENT PATIENTS -->
                <div class="section">
                    <div class="section-header">
                        <h2>Recent Consultations</h2>
                    </div>

                    <div class="empty-state">
                        <p>👥 No recent consultations</p>
                    </div>
                </div>

            </c:if>

        </div>
    </div>

</body>
</html>
