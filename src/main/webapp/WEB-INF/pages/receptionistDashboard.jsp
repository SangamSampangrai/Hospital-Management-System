<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Receptionist Dashboard - Hospital Management System</title>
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
            <a href="${pageContext.request.contextPath}/patient?action=list" class="nav-item active">
                <span class="nav-icon">👥</span>
                <span class="nav-text">All Patients</span>
            </a>
            <a href="${pageContext.request.contextPath}/patient?action=add" class="nav-item">
                <span class="nav-icon">➕</span>
                <span class="nav-text">Register Patient</span>
            </a>
            <a href="${pageContext.request.contextPath}/receptionist/appointments" class="nav-item">
                <span class="nav-icon">📅</span>
                <span class="nav-text">Appointments</span>
            </a>
        </nav>

        <div class="sidebar-footer">
            <div class="user-profile">
                <span class="avatar">R</span>
                <span class="username">${username}</span>
            </div>
            <a href="${pageContext.request.contextPath}/logout" class="logout-btn">Logout</a>
        </div>
    </div>

    <!-- MAIN CONTENT -->
    <div class="main-content">
        <!-- TOP BAR -->
        <div class="topbar">
            <h1 class="page-title">Patient Management</h1>
            <div class="topbar-right">
                <div class="search-box">
                    <input type="text" id="searchInput" placeholder="Search patients..." onkeyup="filterPatients()">
                    <span class="search-icon">🔍</span>
                </div>
            </div>
        </div>

        <!-- CONTENT AREA -->
        <div class="content">

            <!-- SUCCESS MESSAGE -->
            <c:if test="${not empty successMsg}">
                <div class="alert alert-success">
                    ✓ ${successMsg}
                </div>
            </c:if>

            <!-- ERROR MESSAGE -->
            <c:if test="${not empty errorMsg}">
                <div class="alert alert-error">
                    ✗ ${errorMsg}
                </div>
            </c:if>

            <!-- STATS SECTION -->
            <div class="stats-grid">
                <div class="stat-card">
                    <div class="stat-icon patients">👥</div>
                    <div class="stat-content">
                        <h3>${totalPatients}</h3>
                        <p>Total Patients</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon">🆕</div>
                    <div class="stat-content">
                        <h3>0</h3>
                        <p>New This Month</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon">📅</div>
                    <div class="stat-content">
                        <h3>0</h3>
                        <p>Today's Visits</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon">✓</div>
                    <div class="stat-content">
                        <h3>0</h3>
                        <p>Checkups Done</p>
                    </div>
                </div>
            </div>

            <!-- QUICK ACTIONS -->
            <div class="section">
                <div class="section-header">
                    <h2>Quick Actions</h2>
                </div>
                <div class="action-buttons">
                    <a href="${pageContext.request.contextPath}/register" class="btn-primary">➕ Register New Patient</a>
                    <button class="btn-secondary" onclick="scheduleAppointment()">📅 Schedule Appointment</button>
                </div>
            </div>

            <!-- PATIENTS TABLE -->
            <div class="section">
                <div class="section-header">
                    <h2>Patient List</h2>
                </div>

                <c:if test="${not empty patients}">
                    <div class="table-wrapper">
                        <table class="data-table" id="patientsTable">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Name</th>
                                    <th>Phone</th>
                                    <th>Gender</th>
                                    <th>Blood Group</th>
                                    <th>Registered By</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="patient" items="${patients}">
                                    <tr class="patient-row">
                                        <td>#${patient.patientId}</td>
                                        <td class="name-cell">${patient.fullName}</td>
                                        <td>${patient.phone}</td>
                                        <td>
                                            <span class="badge">${patient.gender}</span>
                                        </td>
                                        <td>${patient.bloodGroup}</td>
                                        <td>${patient.registeredByName}</td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/patient?action=view&id=${patient.patientId}" 
                                               class="btn-sm btn-view">View</a>
                                            <a href="${pageContext.request.contextPath}/patient?action=edit&id=${patient.patientId}" 
                                               class="btn-sm btn-edit">Edit</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:if>

                <c:if test="${empty patients}">
                    <div class="empty-state">
                        <p>👥 No patients found</p>
                        <a href="${pageContext.request.contextPath}/register" class="btn-primary">Register First Patient</a>
                    </div>
                </c:if>
            </div>

        </div>
    </div>

    <script>
        function filterPatients() {
            const input = document.getElementById('searchInput');
            const filter = input.value.toLowerCase();
            const table = document.getElementById('patientsTable');
            const rows = table.getElementsByClassName('patient-row');

            for (let i = 0; i < rows.length; i++) {
                const nameCell = rows[i].getElementsByClassName('name-cell')[0];
                if (nameCell) {
                    const text = nameCell.textContent || nameCell.innerText;
                    rows[i].style.display = text.toLowerCase().includes(filter) ? '' : 'none';
                }
            }
        }

        function scheduleAppointment() {
            alert('Appointment scheduling functionality coming soon!');
        }

        // Remove alert after 5 seconds
        document.querySelectorAll('.alert').forEach(alert => {
            setTimeout(() => {
                alert.style.display = 'none';
            }, 5000);
        });
    </script>
</body>
</html>
