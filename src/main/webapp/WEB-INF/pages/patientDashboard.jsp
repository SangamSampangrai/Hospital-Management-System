<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Patient Dashboard - Hospital Management System</title>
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
            <a href="${pageContext.request.contextPath}/patient?action=view&self=true" class="nav-item active">
                <span class="nav-icon">👤</span>
                <span class="nav-text">My Profile</span>
            </a>
            <a href="${pageContext.request.contextPath}/patient?action=appointments" class="nav-item">
                <span class="nav-icon">📅</span>
                <span class="nav-text">My Appointments</span>
            </a>
            <a href="${pageContext.request.contextPath}/patient?action=records" class="nav-item">
                <span class="nav-icon">📋</span>
                <span class="nav-text">Medical Records</span>
            </a>
            <a href="${pageContext.request.contextPath}/patient?action=prescriptions" class="nav-item">
                <span class="nav-icon">💊</span>
                <span class="nav-text">Prescriptions</span>
            </a>
        </nav>

        <div class="sidebar-footer">
            <div class="user-profile">
                <span class="avatar">P</span>
                <span class="username">${sessionScope.username}</span>
            </div>
            <a href="${pageContext.request.contextPath}/logout" class="logout-btn">Logout</a>
        </div>
    </div>

    <!-- MAIN CONTENT -->
    <div class="main-content">
        <!-- TOP BAR -->
        <div class="topbar">
            <h1 class="page-title">Patient Dashboard</h1>
            <div class="topbar-right">
                <div class="time">${currentTime}</div>
            </div>
        </div>

        <!-- CONTENT AREA -->
        <div class="content">

            <c:if test="${not empty patient}">
                <!-- PROFILE SECTION -->
                <div class="profile-section">
                    <div class="profile-header">
                        <div class="profile-avatar">
                            ${patient.fullName}
                        </div>
                        <div class="profile-info">
                            <h2>${patient.fullName}</h2>
                            <p class="subtext">Patient ID: #${patient.patientId}</p>
                            <p class="subtext">Gender: ${patient.gender}</p>                        </div>
                        <button class="btn-secondary" onclick="editProfile()">Edit Profile</button>
                    </div>

                    <div class="profile-details">
                        <div class="detail-card">
                            <span class="detail-label">Blood Group</span>
                            <span class="detail-value">${patient.bloodGroup}</span>
                        </div>
                        <div class="detail-card">
                            <span class="detail-label">Phone</span>
                            <span class="detail-value">${patient.phone}</span>
                        </div>
                        <div class="detail-card">
                            <span class="detail-label">Date of Birth</span>
                            <span class="detail-value">${patient.dob}</span>
                        </div>
                        <div class="detail-card">
                            <span class="detail-label">Address</span>
                            <span class="detail-value">${patient.address}</span>
                        </div>
                    </div>
                </div>

                <!-- STATS SECTION -->
                <div class="stats-grid">
                    <div class="stat-card">
                        <div class="stat-icon">📅</div>
                        <div class="stat-content">
                            <h3>0</h3>
                            <p>Upcoming Appointments</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">✓</div>
                        <div class="stat-content">
                            <h3>0</h3>
                            <p>Completed Visits</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">👨‍⚕️</div>
                        <div class="stat-content">
                            <h3>0</h3>
                            <p>Assigned Doctors</p>
                        </div>
                    </div>
                    <div class="stat-card">
                        <div class="stat-icon">💊</div>
                        <div class="stat-content">
                            <h3>0</h3>
                            <p>Active Prescriptions</p>
                        </div>
                    </div>
                </div>

                <!-- QUICK ACTIONS -->
                <div class="section">
                    <h2>Quick Actions</h2>
                    <div class="action-buttons">
                        <button class="btn-primary" onclick="bookAppointment()">📅 Book Appointment</button>
                        <button class="btn-secondary" onclick="viewRecords()">📋 View Medical Records</button>
                        <button class="btn-secondary" onclick="contactSupport()">💬 Contact Support</button>
                    </div>
                </div>

                <!-- UPCOMING APPOINTMENTS -->
                <div class="section">
                    <div class="section-header">
                        <h2>Upcoming Appointments</h2>
                        <button class="btn-primary" onclick="bookAppointment()">+ Book New</button>
                    </div>

                    <div class="empty-state">
                        <p>📅 No upcoming appointments</p>
                        <button class="btn-primary" onclick="bookAppointment()">Schedule One Now</button>
                    </div>
                </div>

                <!-- RECENT VISITS -->
                <div class="section">
                    <div class="section-header">
                        <h2>Recent Visits</h2>
                    </div>

                    <div class="empty-state">
                        <p>👥 No visit history</p>
                    </div>
                </div>

                <!-- MEDICAL ALERTS -->
                <div class="section">
                    <div class="section-header">
                        <h2>Health Information</h2>
                    </div>

                    <div class="health-info">
                        <div class="info-card">
                            <span class="info-label">Last Checkup</span>
                            <span class="info-value">No records</span>
                        </div>
                        <div class="info-card">
                            <span class="info-label">Allergies</span>
                            <span class="info-value">None documented</span>
                        </div>
                        <div class="info-card">
                            <span class="info-label">Current Medications</span>
                            <span class="info-value">None</span>
                        </div>
                        <div class="info-card">
                            <span class="info-label">Chronic Conditions</span>
                            <span class="info-value">None</span>
                        </div>
                    </div>
                </div>

            </c:if>

        </div>
    </div>

    <script>
        function editProfile() {
            alert('Edit profile functionality coming soon!');
        }

        function bookAppointment() {
            alert('Appointment booking functionality coming soon!');
        }

        function viewRecords() {
            alert('Medical records functionality coming soon!');
        }

        function contactSupport() {
            alert('Support contact coming soon!');
        }
    </script>
</body>
</html>
