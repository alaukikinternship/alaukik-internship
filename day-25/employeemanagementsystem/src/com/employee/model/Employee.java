
package com.employee.model;

public class Employee {

    private int employeeId;
    private String employeeName;
    private String designation;
    private String gender;
    private double salary;
    private boolean isIndian;
    private String panCardNumber;
    private String aadharCardNumber;

   
    public Employee() {
    }

    
    public Employee(int employeeId, String employeeName,
                    String designation, String gender,
                    double salary, boolean isIndian,
                    String panCardNumber, String aadharCardNumber) {

        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.designation = designation;
        this.gender = gender;
        this.salary = salary;
        this.isIndian = isIndian;
        this.panCardNumber = panCardNumber;
        this.aadharCardNumber = aadharCardNumber;
    }

    
    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public void setEmployeeName(String employeeName) {
        this.employeeName = employeeName;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public boolean isIndian() {
        return isIndian;
    }

    public void setIndian(boolean isIndian) {
        this.isIndian = isIndian;
    }

    public String getPanCardNumber() {
        return panCardNumber;
    }

    public void setPanCardNumber(String panCardNumber) {
        this.panCardNumber = panCardNumber;
    }

    public String getAadharCardNumber() {
        return aadharCardNumber;
    }

    public void setAadharCardNumber(String aadharCardNumber) {
        this.aadharCardNumber = aadharCardNumber;
    }
}
