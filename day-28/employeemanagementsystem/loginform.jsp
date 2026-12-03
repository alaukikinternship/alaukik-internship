
<jsp:useBean id="loginBean" class="com.employee.beans.LoginBean" scope="request"/>
<jsp:useBean id="errorBean" class="com.employee.beans.ErrorBean" scope="request"/>

<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">

    <title>Employee Login</title>

    <!-- Bootstrap CSS -->
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

    <!-- Bootstrap Icons -->
    <link rel="stylesheet"
          href="https://cdn.jsdelivr.net/npm/bootstrap-icons@1.11.3/font/bootstrap-icons.min.css">

    <!-- Custom CSS -->
    <link rel="stylesheet" href="css/style.css">

</head>
<body>

    <div class="login-container">

        <div class="login-box">

            <!-- Logo -->
            <div class="text-center mb-4">

                <div class="login-icon">
                    <i class="bi bi-people-fill"></i>
                </div>

                <h2>Employee Login</h2>

                <p class="subtitle">
                    Employee Management System
                </p>

            </div>

            <!-- Login Form -->
            <form action="login.jsp" method="post" id="loginForm">

                <!-- Error Message -->
                <div style="color: red; text-align: center;">
                    ${errorBean.errorMessage}
                </div>

                <!-- Username -->
                <div class="mb-3">

                    <label class="form-label">
                        <i class="bi bi-person"></i> Username
                    </label>

                    <input type="text"
                           name="username"
                           value="${loginBean.username}"
                           class="form-control"
                           placeholder="Enter username"
                           required>

                </div>

                <!-- Password -->
                <div class="mb-4">

                    <label class="form-label">
                        <i class="bi bi-lock"></i> Password
                    </label>

                    <div class="input-group">

                        <input type="password"
                               name="password"
                               id="password"
 value="${loginBean.password}"
                               class="form-control"
                               placeholder="Enter password"
                               required>

                        <button class="btn btn-outline-secondary"
                                type="button"
                                id="togglePassword">

                            <i class="bi bi-eye-slash"></i>

                        </button>

                    </div>

                </div>

                <!-- Login Button -->
                <button type="submit" class="btn login-btn w-100">

                    <i class="bi bi-box-arrow-in-right"></i>
                    Login

                </button>

            </form>

        </div>

    </div>

    <!-- Custom JavaScript -->
    <script src="js/script.js"></script>

</body>
</html>
