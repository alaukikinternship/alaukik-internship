
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<jsp:useBean scope="request" id="employeeBean"
    class="com.employee.beans.EmployeeBean"/>

<jsp:useBean scope="request" id="errorBean"
    class="com.employee.beans.ErrorBean"/>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Add Employee</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <!-- Dashboard CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/deshboard.css">

    <!-- Add Employee CSS -->
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/addemployee.css">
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

            <h5>Update Employee</h5>

            <div class="admin-profile">
                <i class="bi bi-person-circle"></i>
                <span>Admin</span>
            </div>

        </nav>

        <!-- Content Area -->
        <div class="content-area">

            <h3>Update Employee Details</h3>

            <p class="text-muted">
               Update employee details and keep your organization records up to date.
</p>

            <!-- Employee Form Card -->
            <div class="employee-form-card mt-4">

                <div class="form-card-header">
                    <h5>
                        <i class="bi bi-person-plus-fill me-2"></i>
                        Employee Information
                    </h5>
                </div>

                <div class="form-card-body">

                    <!-- Server Error Message -->
                    <div style="color:red; margin-bottom:15px;" id="error">
                        ${errorBean.errorMessage}
                    </div>

                    <form id="employeeForm"
                          action="update.jsp"
                          method="post">

                        <div class="row g-3">
<!-- Employee ID -->
<div class="col-md-6">

    <label class="form-label">
        Employee ID
    </label>

    <input type="number"
           class="form-control"
           name="id"
           id="employee_id"
           value="${employeeBean.id}"
           placeholder="Enter Employee ID"
           required
           readonly>

</div>


                            <!-- Employee Name -->
                            <div class="col-md-6">

                                <label class="form-label">
                                    Employee Name
                                </label>

                                <input type="text"
                                       class="form-control"
                                       name="name"
                                       id="employee_name"
                                       value="${employeeBean.name}"
                                       placeholder="Enter employee name"
                                       required>

                            </div>

                            <!-- Designation -->
                            <div class="col-md-6">

                                <label class="form-label">
                                    Designation
                                </label>

                                <input type="text"
                                       class="form-control"
                                       name="designation"
                                       id="employee_designation"
                                       value="${employeeBean.designation}"
                                       placeholder="Enter designation"
                                       required>

                            </div>

                            <!-- Gender -->
                            <div class="col-md-6">

                                <label class="form-label">
                                    Gender
                                </label>

                                <select class="form-select"
                                        name="gender"
                                        required>

                                    <option value="">Select Gender</option>

                                    <option value="Male"
                                        ${employeeBean.gender == 'Male' ? 'selected' : ''}>
                                        Male
                                    </option>

                                    <option value="Female"
                                        ${employeeBean.gender == 'Female' ? 'selected' : ''}>
                                        Female
                                    </option>

                                    <option value="Other"
                                        ${employeeBean.gender == 'Other' ? 'selected' : ''}>
                                        Other
                                    </option>

                                </select>

                            </div>

                            <!-- Salary -->
                            <div class="col-md-6">

                                <label class="form-label">
                                    Salary
                                </label>

                                <input type="number"
                                       class="form-control"
                                       name="salary"
                                       id="employee_salary"
                                       value="${employeeBean.salary}"
                                       placeholder="Enter salary"
                                       min="0"
                                       step="0.01"
                                       required>

                            </div>

                            <!-- Indian Citizen -->
                            <div class="col-md-6">

                                <label class="form-label">
                                    Indian Citizen
                                </label>

                                <select class="form-select"
                                        name="isIndian"
                                        required>

                                    <option value="">Select Option</option>

                                    <option value="true"
                                        ${employeeBean.isIndian ? 'selected' : ''}>
                                        Yes
                                    </option>

                                    <option value="false"
                                        ${!employeeBean.isIndian ? 'selected' : ''}>
                                        No
                                    </option>

                                </select>

                            </div>

                            <!-- PAN Card -->
                            <div class="col-md-6">

                                <label class="form-label">
                                    PAN Card Number
                                </label>

                                <input type="text"
                                       class="form-control"
                                       name="panCardNumber"
                                       id="employee_pancardnumber"
                                       value="${employeeBean.panCardNumber}"
                                       placeholder="Enter PAN number"
                                       maxlength="10"
                                       required>

                            </div>

                            <!-- Aadhar Card -->
                            <div class="col-md-6">

                                <label class="form-label">
                                    Aadhar Card Number
                                </label>

                                <input type="text"
                                       class="form-control"
                                       name="aadharCardNumber"
                                       id="employee_aadharcardnumber"
                                       value="${employeeBean.aadharCardNumber}"
                                       placeholder="Enter Aadhar number"
                                       maxlength="12"
                                       required>

                            </div>

                        </div>

                        <!-- Buttons -->
                        <div class="form-buttons mt-4">

                            <button type="submit"
                                    class="btn btn-primary">

                                <i class="bi bi-person-plus me-1"></i>
                                Update Employee

                            </button>

                            <a href="deshboard.jsp"
                               class="btn btn-secondary">

                                <i class="bi bi-arrow-left me-1"></i>
                                Back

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

<!-- Add Employee JavaScript -->
<script src="${pageContext.request.contextPath}/js/addemployee.js"></script>

</body>
</html>
