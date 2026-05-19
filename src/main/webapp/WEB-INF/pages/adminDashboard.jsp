<%@ page contentType="text/html; charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Admin Dashboard - Hospital Management System</title>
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
            <a href="${pageContext.request.contextPath}/admin/dashboard" class="nav-item active">
                <span class="nav-icon">📊</span>
                <span class="nav-text">Dashboard</span>
            </a>
            <a href="${pageContext.request.contextPath}/doctor?action=list" class="nav-item">
                <span class="nav-icon">👨‍⚕️</span>
                <span class="nav-text">Doctors</span>
            </a>
            <a href="${pageContext.request.contextPath}/patient?action=list" class="nav-item">
                <span class="nav-icon">👥</span>
                <span class="nav-text">Patients</span>
            </a>
        </nav>

        <div class="sidebar-footer">
            <div class="user-profile">
                <span class="avatar">A</span>
                <span class="username">${username}</span>
            </div>
            <a href="${pageContext.request.contextPath}/logout" class="logout-btn">Logout</a>
        </div>
    </div>

    <!-- MAIN CONTENT -->
    <div class="main-content">
        <!-- TOP BAR -->
        <div class="topbar">
            <h1 class="page-title">Admin Dashboard</h1>
            <div class="topbar-right">
                <div class="time">${currentTime}</div>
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
                    <div class="stat-icon doctors">👨‍⚕️</div>
                    <div class="stat-content">
                        <h3>${totalDoctors}</h3>
                        <p>Active Doctors</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon patients">👥</div>
                    <div class="stat-content">
                        <h3>${totalPatients}</h3>
                        <p>Total Patients</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon appointments">📅</div>
                    <div class="stat-content">
                        <h3>0</h3>
                        <p>Appointments Today</p>
                    </div>
                </div>
                <div class="stat-card">
                    <div class="stat-icon revenue">💰</div>
                    <div class="stat-content">
                        <h3>₹0</h3>
                        <p>Revenue (Month)</p>
                    </div>
                </div>
            </div>

            <!-- DOCTORS SECTION -->
            <div class="section">
                <div class="section-header">
                    <h2>Manage Doctors</h2>
                    <button class="btn-primary" onclick="openAddDoctorModal()">+ Add Doctor</button>
                </div>

                <c:if test="${not empty doctors}">
                    <div class="table-wrapper">
                        <table class="data-table">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Name</th>
                                    <th>Department</th>
                                    <th>Phone</th>
                                    <th>Status</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="doc" items="${doctors}">
                                    <tr>
                                        <td>#${doc.doctorId}</td>
                                        <td>${doc.fullName}</td>
                                        <td>${doc.deptName}</td>
                                        <td>${doc.phone}</td>
                                        <td>
                                            <span class="status-badge ${doc.status == 'active' ? 'active' : 'inactive'}">
                                                ${doc.status}
                                            </span>
                                        </td>
                                        <td>
                                            <button class="btn-sm btn-edit" onclick="editDoctor(${doc.doctorId})">Edit</button>
                                            <a href="${pageContext.request.contextPath}/doctor?action=delete&id=${doc.doctorId}" 
                                               class="btn-sm btn-delete" onclick="return confirm('Delete this doctor?')">Delete</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:if>
            </div>

            <!-- PATIENTS SECTION -->
            <div class="section">
                <div class="section-header">
                    <h2>Recent Patients</h2>
                    <a href="${pageContext.request.contextPath}/patient?action=list" class="btn-secondary">View All</a>
                </div>

                <c:if test="${not empty patients}">
                    <div class="table-wrapper">
                        <table class="data-table">
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Name</th>
                                    <th>Phone</th>
                                    <th>Blood Group</th>
                                    <th>Registered By</th>
                                    <th>Actions</th>
                                </tr>
                            </thead>
                            <tbody>
                                <c:forEach var="pat" items="${patients}" begin="0" end="4">
                                    <tr>
                                        <td>#${pat.patientId}</td>
                                        <td>${pat.fullName}</td>
                                        <td>${pat.phone}</td>
                                        <td>${pat.bloodGroup}</td>
                                        <td>${pat.registeredByName}</td>
                                        <td>
                                            <a href="${pageContext.request.contextPath}/patient?action=view&id=${pat.patientId}" 
                                               class="btn-sm btn-view">View</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </tbody>
                        </table>
                    </div>
                </c:if>
            </div>

        </div>
    </div>

    <!-- ADD DOCTOR MODAL -->
    <div id="addDoctorModal" class="modal">
        <div class="modal-content">
            <span class="close" onclick="closeAddDoctorModal()">&times;</span>
            <h2>Add Doctor</h2>

            <form method="post" action="${pageContext.request.contextPath}/doctor">
                <input type="hidden" name="action" value="add">

                <input type="text" name="fullName" placeholder="Full Name" required>
                <input type="email" name="email" placeholder="Email" required>
                <input type="tel" name="phone" placeholder="Phone" required>
                <input type="text" name="specialization" placeholder="Specialization" required>
                
                <select name="deptId" required>
                    <option value="">Select Department</option>
                    <option value="1">Cardiology</option>
                    <option value="2">Neurology</option>
                    <option value="3">Orthopedics</option>
                </select>

                <input type="number" name="userId" placeholder="User ID" required>

                <button type="submit" class="btn-primary">Add Doctor</button>
            </form>
        </div>
    </div>

    <script>
        function openAddDoctorModal() {
            document.getElementById('addDoctorModal').style.display = 'block';
        }

        function closeAddDoctorModal() {
            document.getElementById('addDoctorModal').style.display = 'none';
        }

        window.onclick = function(event) {
            let modal = document.getElementById('addDoctorModal');
            if (event.target == modal) {
                modal.style.display = 'none';
            }
        }

        function editDoctor(doctorId) {
            window.location.href = '${pageContext.request.contextPath}/doctor?action=edit&id=' + doctorId;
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
