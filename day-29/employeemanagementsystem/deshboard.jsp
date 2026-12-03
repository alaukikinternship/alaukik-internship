
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Employee Dashboard</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <!-- Custom CSS -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/deshboard.css">



</head>

<body>
<div class="dashboard-container">
<jsp:include page="sidebar.jsp"/>
    <!-- Main Content -->
    <div class="main-content">

        <!-- Top Navbar -->
        <nav class="top-navbar">

            <button class="btn menu-btn" id="menuToggle">
                <i class="bi bi-list"></i>
            </button>

            <h5>Dashboard</h5>

            <div class="admin-profile">
                <i class="bi bi-person-circle"></i>
                <span>Admin</span>
            </div>

        </nav>

        <!-- Dashboard Content -->
        <div class="content-area">

            <h3>Welcome, Admin!</h3>

            <p class="text-muted">
                Here's what's happening in your organization today.
            </p>

            <!-- Statistics Cards -->
            <div class="row g-4 mt-2">

                <div class="col-md-4">

                    <div class="stat-card blue">
                        <div>
                            <p>Total Employees</p>
                            <h2>120</h2>
                        </div>

                        <i class="bi bi-people-fill"></i>
                    </div>

                </div>

                <div class="col-md-4">

                    <div class="stat-card green">
                        <div>
                            <p>Active Employees</p>
                            <h2>110</h2>
                        </div>

                        <i class="bi bi-person-check-fill"></i>
                    </div>

                </div>

                <div class="col-md-4">

                    <div class="stat-card orange">
                        <div>
                            <p>New Employees</p>
                            <h2>10</h2>
                        </div>

                        <i class="bi bi-person-plus-fill"></i>
                    </div>

                </div>

            </div>

            <!-- Quick Actions -->
            <div class="quick-section mt-5">

                <h4>Quick Actions</h4>

                <div class="row g-4 mt-2">

                    <div class="col-md-6">

                        <a href="${pageContext.request.contextPath}/employeeListServlet" class="action-card">
                            <i class="bi bi-people-fill"></i>
                            <div>
                                <h5>View Employees</h5>
                                <p>Manage all employee records</p>
                            </div>
                        </a>

                    </div>

                    <div class="col-md-6">

                        <a href="addemployee.jsp" class="action-card">
                            <i class="bi bi-person-plus-fill"></i>
                            <div>
                                <h5>Add Employee</h5>
                                <p>Add a new employee record</p>
                            </div>
                        </a>

                    </div>

                </div>

            </div>

        </div>

    </div>

</div>
<!-- Custom JavaScript -->
<script src="${pageContext.request.contextPath}/js/deshboard.js"></script>

</body>
</html>
