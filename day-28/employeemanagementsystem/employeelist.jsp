
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>

    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Employee List</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <!-- Dashboard CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/deshboard.css">

    <!-- Employee List CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/employeelist.css">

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

            <h5>Employee List</h5>

            <div class="admin-profile">
                <i class="bi bi-person-circle"></i>
                <span>Admin</span>
            </div>

        </nav>

        <!-- Content Area -->
        <div class="content-area">

            <div class="d-flex justify-content-between align-items-center flex-wrap gap-3">

                <div>
                    <h3>Employee List</h3>

                    <p class="text-muted">
                        Manage all employees in your organization.
                    </p>
                </div>

                <a href="addemployee.jsp" class="btn btn-primary">
                    <i class="bi bi-person-plus me-1"></i>
                    Add Employee
                </a>

            </div>

            <!-- Employee List Card -->
            <div class="employee-list-card mt-4">

                <div class="employee-list-header">

                    <h5>
                        <i class="bi bi-people-fill me-2"></i>
                        All Employees
                    </h5>

                    <!-- Search -->
                    <div class="search-box">

                        <i class="bi bi-search"></i>

                        <input type="text"
                               id="searchEmployee"
                               class="form-control"
                               placeholder="Search employee..."
                               autocomplete="off">

                    </div>

                </div>

                <!-- Employee Table -->
                <div class="table-responsive">

                    <table class="table table-hover align-middle">

                        <thead>
                            <tr>
                                <th>ID</th>
                                <th>Employee Name</th>
                                <th>Designation</th>
                                <th>Gender</th>
                                <th>Salary</th>
                                <th>Indian Citizen</th>
				  <th>Action</th>
                            </tr>
                        </thead>

                        <tbody id="employeeTable">

                            <c:choose>

                                <c:when test="${not empty employeeBean}">

                                    <c:forEach var="employee" items="${employeeBean}">

                                        <tr>

                                            <td>
                                                <c:out value="${employee.id}"/>
                                            </td>

                                            <td>
                                                <strong>
                                                    <c:out value="${employee.name}"/>
                                                </strong>
                                            </td>

                                            <td>
                                                <c:out value="${employee.designation}"/>
                                            </td>

                                            <td>
                                                <c:out value="${employee.gender}"/>
                                            </td>

                                            <td>
                                                ₹ <c:out value="${employee.salary}"/>
                                            </td>

                                            <td>

                                                <c:choose>

                                                    <c:when test="${employee.isIndian}">
                                                        <span class="badge bg-success">
                                                            Yes
                                                        </span>
                                                    </c:when>

                                                    <c:otherwise>
                                                        <span class="badge bg-secondary">
                                                            No
                                                        </span>
                                                    </c:otherwise>

                                                </c:choose>

                                            </td>

<td>
    <div class="d-flex gap-2">

        <!-- Update Button -->
        <a href="${pageContext.request.contextPath}/updateEmployee?id=${employee.id}"
           class="btn btn-sm btn-primary">
            <i class="bi bi-pencil-square"></i>
            Update
        </a>

        <!-- Delete Button -->
        <a href="${pageContext.request.contextPath}/deleteEmployee?id=${employee.id}"
           class="btn btn-sm btn-danger">
            <i class="bi bi-trash"></i>
            Delete
        </a>

    </div>
</td>

                                        </tr>

                                    </c:forEach>

                                </c:when>

                                <c:otherwise>

                                    <tr>
                                        <td colspan="6" class="text-center py-4">

                                            <i class="bi bi-inbox fs-2 text-muted"></i>

                                            <p class="text-muted mb-0 mt-2">
                                                No employees found.
                                            </p>

                                        </td>

                                    </tr>

                                </c:otherwise>

                            </c:choose>

                        </tbody>

                    </table>

                </div>

                <!-- Search Result Message -->
                <div id="noSearchResult"
                     class="text-center text-muted py-3"
                     style="display:none;">

                    <i class="bi bi-search fs-3"></i>

                    <p class="mb-0 mt-2">
                        No matching employee found.
                    </p>

                </div>

            </div>

        </div>

    </div>

</div>

<!-- Dashboard JavaScript -->
<script src="${pageContext.request.contextPath}/js/deshboard.js"></script>

<!-- Employee List JavaScript -->
<script src="${pageContext.request.contextPath}/js/employeelist.js"></script>

</body>
</html>
