
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<jsp:useBean scope="request" id="employeeBean"
    class="com.employee.beans.EmployeeBean"/>

<jsp:useBean scope="request" id="errorBean"
    class="com.employee.beans.ErrorBean"/>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Delete Employee</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <!-- Dashboard CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/deshboard.css">

</head>

<body>

<div class="dashboard-container">

 <jsp:include page="sidebar.jsp"/>


    <!-- Main Content -->
    <div class="main-content">

        <!-- Navbar -->
        <nav class="top-navbar">

            <button class="btn menu-btn" id="menuToggle">
                <i class="bi bi-list"></i>
            </button>

            <h5>Delete Employee</h5>

            <div class="admin-profile">
                <i class="bi bi-person-circle"></i>
                <span>Admin</span>
            </div>

        </nav>

        <!-- Content Area -->
        <div class="content-area">

            <h3>Delete Employee</h3>

            <p class="text-muted">
                Review employee information before deleting the record.
            </p>

            <!-- Error Message -->
            <div class="text-danger mb-3">
                <c:out value="${errorBean.errorMessage}"/>
            </div>

            <!-- Employee Details Card -->
            <div class="card shadow-sm border-0 mt-4">

                <div class="card-header bg-white py-3">

                    <h5 class="mb-0">
                        <i class="bi bi-person-vcard-fill me-2"></i>
                        Employee Information
                    </h5>

                </div>

                <div class="card-body p-4">

                    <div class="row g-4">

                        <div class="col-md-6">
                            <label class="form-label text-muted">Employee ID</label>
                            <div class="form-control bg-light">
                                <c:out value="${employeeBean.id}"/>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label text-muted">Employee Name</label>
                            <div class="form-control bg-light">
                                <c:out value="${employeeBean.name}"/>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label text-muted">Designation</label>
                            <div class="form-control bg-light">
                                <c:out value="${employeeBean.designation}"/>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label text-muted">Gender</label>
                            <div class="form-control bg-light">
                                <c:out value="${employeeBean.gender}"/>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label text-muted">Salary</label>
                            <div class="form-control bg-light">
                                ₹ <c:out value="${employeeBean.salary}"/>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label text-muted">Indian Citizen</label>
                            <div class="form-control bg-light">

                                <c:choose>
                                    <c:when test="${employeeBean.isIndian}">
                                        Yes
                                    </c:when>
                                    <c:otherwise>
                                        No
                                    </c:otherwise>
                                </c:choose>

                            </div>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label text-muted">PAN Card Number</label>
                            <div class="form-control bg-light">
                                <c:out value="${employeeBean.panCardNumber}"/>
                            </div>
                        </div>

                        <div class="col-md-6">
                            <label class="form-label text-muted">Aadhar Card Number</label>
                            <div class="form-control bg-light">
                                <c:out value="${employeeBean.aadharCardNumber}"/>
                            </div>
                        </div>

                    </div>

                    <hr class="my-4">

                    <!-- Confirmation Message -->
                    <div class="alert alert-warning text-center">

                        <i class="bi bi-exclamation-triangle-fill me-2"></i>

                        <strong>Are you sure you want to delete this employee?</strong>

                        <p class="mb-0 mt-2">
                            This action cannot be undone.
                        </p>

                    </div>

                    <!-- Delete Form -->
                    <form action="${pageContext.request.contextPath}/deleteEmployeeServlet"
                          method="post">

                        <input type="hidden"
                               name="id"
                               value="${employeeBean.id}">

                        <!-- Buttons -->
                        <div class="d-flex justify-content-center gap-3">

                            <button type="submit"
                                    class="btn btn-danger px-4">

                                <i class="bi bi-trash me-1"></i>
                                Yes, Delete Employee

                            </button>

                            <a href="${pageContext.request.contextPath}/employeeListServlet"
                               class="btn btn-secondary px-4">

                                <i class="bi bi-x-circle me-1"></i>
                                No, Cancel

                            </a>

                        </div>

                    </form>

                </div>

            </div>

        </div>

    </div>

</div>

<!-- Dashboard JavaScript -->
<script src="${pageContext.request.contextPath}/js/deshboard.js"></script>

<!-- Bootstrap JavaScript -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>
