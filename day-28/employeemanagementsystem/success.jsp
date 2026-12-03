
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Employee Added Successfully</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <!-- Dashboard CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/deshboard.css">

    <!-- Success CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/success.css">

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

            <h5>Success</h5>

            <div class="admin-profile">
                <i class="bi bi-person-circle"></i>
                <span>Admin</span>
            </div>

        </nav>

        <!-- Content Area -->
        <div class="content-area">

            <h3>Employee Management</h3>

            <p class="text-muted">
                Employee record operation completed.
            </p>

            <!-- Success Card -->
            <div class="success-card">

                <div class="success-icon">
                    <i class="bi bi-check-lg"></i>
                </div>

                <h3>Success!</h3>

                <h5>    ${message}</h5>

                
                

                <div class="success-buttons">

                    <a href="deshboard.jsp" class="btn btn-primary">
                        <i class="bi bi-grid me-1"></i>
                        Dashboard
                    </a>

                    <a href="employeelist.jsp" class="btn btn-success">
                        <i class="bi bi-people me-1"></i>
                        View Employees
                    </a>

                </div>

            </div>

        </div>

    </div>

</div>

<!-- Dashboard JavaScript -->
<script src="${pageContext.request.contextPath}/js/deshboard.js"></script>

</body>
</html>
