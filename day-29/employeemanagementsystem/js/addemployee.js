
document.addEventListener("DOMContentLoaded", function () {

    const employeeForm = document.getElementById("employeeForm");

    employeeForm.addEventListener("submit", function (event) {

        const name = document.getElementById("employee_name").value.trim();

        const designation = document.getElementById("employee_designation").value.trim();

        const salary = document.getElementById("employee_salary").value;

        const pan = document.getElementById("employee_pancardnumber").value.trim().toUpperCase();

        const aadhar = document.getElementById("employee_aadharcardnumber").value.trim();


        // Employee Name Validation
        if (name.length < 3) {
            alert("Employee name must contain at least 3 characters.");
            event.preventDefault();
            return;
        }


        // Designation Validation
        if (designation.length < 2) {
            alert("Please enter a valid designation.");
            event.preventDefault();
            return;
        }


        // Salary Validation
        if (salary === "" || Number(salary) < 0) {
            alert("Please enter a valid salary.");
            event.preventDefault();
            return;
        }


        // PAN Card Validation
        const panPattern = /^[A-Z]{5}[0-9]{4}[A-Z]$/;

        if (!panPattern.test(pan)) {
            alert("Please enter a valid PAN Card number.");
            event.preventDefault();
            return;
        }


        // Aadhar Card Validation
        const aadharPattern = /^[0-9]{12}$/;

        if (!aadharPattern.test(aadhar)) {
            alert("Aadhar number must contain exactly 12 digits.");
            event.preventDefault();
            return;
        }

    });

});
