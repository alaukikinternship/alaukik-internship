package com.employee.service;
import java.util.*;
import com.employee.dao.*;
import com.employee.exceptions.*;
import com.employee.model.*;

public class EmployeeService
{
    private EmployeeDAO employeeDAO = new EmployeeDAO();
    public void add(Employee employee)throws InvalidEmployeeException
    {
        try
        {
 String employeeName = employee.getEmployeeName();
    String designation = employee.getDesignation();
    String gender = employee.getGender();
    double salary = employee.getSalary();
    boolean isIndian = employee.isIndian();
    String panCardNumber = employee.getPanCardNumber();
    String aadharCardNumber = employee.getAadharCardNumber();

    // Validation
    if (employeeName == null || employeeName.trim().isEmpty()) {
        System.out.println("Employee Name is required!");
        return;
    }

    if (designation == null || designation.trim().isEmpty()) {
        System.out.println("Designation is required!");
        return;
    }

    if (gender == null || gender.trim().isEmpty()) {
        System.out.println("Gender is required!");
        return;
    }

    if (salary <= 0) {
        System.out.println("Invalid Salary!");
        return;
    }

    if (isIndian) {

        if (panCardNumber == null || panCardNumber.trim().length()==0) {
            System.out.println("Invalid PAN!");
            return;
        }

        if (aadharCardNumber == null || aadharCardNumber.trim().length()==0) {
            System.out.println("Invalid Aadhaar!");
            return;
        }
    }
    Employee newEmployee = new Employee();

newEmployee.setEmployeeName(employeeName);
newEmployee.setDesignation(designation);
newEmployee.setGender(gender);
newEmployee.setSalary(salary);
newEmployee.setIndian(isIndian);
newEmployee.setPanCardNumber(panCardNumber);
newEmployee.setAadharCardNumber(aadharCardNumber);

// Send object to DAO
employeeDAO.add(newEmployee);
        }catch(InvalidEmployeeException exception)
        {
            throw new InvalidEmployeeException(exception.getMessage());
        }
    }
    public void update(Employee employee)throws InvalidEmployeeException
    {
 try
    {
        int employeeId = employee.getEmployeeId();
        String employeeName = employee.getEmployeeName();
        String designation = employee.getDesignation();
        String gender = employee.getGender();
        double salary = employee.getSalary();
        boolean isIndian = employee.isIndian();
        String panCardNumber = employee.getPanCardNumber();
        String aadharCardNumber = employee.getAadharCardNumber();

        // Validation

        if(employeeId <= 0)
        {
            System.out.println("Invalid Employee ID!");
            return;
        }

        if(employeeName == null || employeeName.trim().isEmpty())
        {
            System.out.println("Employee Name is required!");
            return;
        }

        if(designation == null || designation.trim().isEmpty())
        {
            System.out.println("Designation is required!");
            return;
        }

        if(gender == null || gender.trim().isEmpty())
        {
            System.out.println("Gender is required!");
            return;
        }

        if(salary <= 0)
        {
            System.out.println("Invalid Salary!");
            return;
        }

        if(isIndian)
        {
            if(panCardNumber == null || panCardNumber.trim().isEmpty())
            {
                System.out.println("Invalid PAN!");
                return;
            }

            if(aadharCardNumber == null || aadharCardNumber.trim().isEmpty())
            {
                System.out.println("Invalid Aadhaar!");
                return;
            }
        }

        // Create New Employee Object

        Employee newEmployee = new Employee();

        newEmployee.setEmployeeId(employeeId);
        newEmployee.setEmployeeName(employeeName.trim());
        newEmployee.setDesignation(designation.trim());
        newEmployee.setGender(gender.trim());
        newEmployee.setSalary(salary);
        newEmployee.setIndian(isIndian);

        newEmployee.setPanCardNumber(
            panCardNumber
        );

        newEmployee.setAadharCardNumber(
            aadharCardNumber
        );

        // Send object to DAO

        employeeDAO.update(newEmployee);

    }
    catch(InvalidEmployeeException exception)
    {
        try
        {
        throw new InvalidEmployeeException(exception.getMessage());
        }catch(Exception ee)
        {
            System.out.println(ee.getMessage());
        }
    }
    }
    public void delete(int employeeId)throws InvalidEmployeeException
    {
 try
    {
        // Validation
        if(employeeId <= 0)
        {
            System.out.println("Invalid Employee ID!");
            return;
        }

        // Send Employee ID to DAO
        employeeDAO.delete(employeeId);

    }
    catch(InvalidEmployeeException exception)
    {
        try
        {
        throw new InvalidEmployeeException(exception.getMessage());
        }catch(Exception ee)
        {
            System.out.println(ee.getMessage());
        }
    }
    }
    public List<Employee>getAll()
    {
         List<Employee> employees=null;
try
    {
        // Get all employees from DAO
        employees = employeeDAO.getAll();

        // Check whether employees exist
        if(employees.isEmpty())
        {
            System.out.println("No Employee Records Found!");
            return employees;
        }

        // Return employee list
   

    }
    catch(InvalidEmployeeException exception)
    {
        try
        {
        throw new InvalidEmployeeException(exception.getMessage());
    }catch(Exception ee)
        {
            System.out.println(ee.getMessage());
        }
    }
         return employees;
    }
    public Employee getByEmployeeId(int employeeId)throws InvalidEmployeeException
    {
try
    {
        // Validation
        if(employeeId <= 0)
        {
            throw new InvalidEmployeeException("Invalid Employee ID!");
        }

        // Get Employee from DAO
        Employee employee = employeeDAO.getByEmployeeId(employeeId);

        // Return Employee Object
        return employee;
    }
    catch(InvalidEmployeeException exception)
    {
        throw new InvalidEmployeeException(exception.getMessage());
    }

    }
}