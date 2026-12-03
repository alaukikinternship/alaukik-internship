package com.employee.dao;
import com.employee.util.*;
import com.employee.model.*;
import com.employee.service.*;
import com.employee.exceptions.*;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.LinkedList;
import java.util.List;
import java.sql.*;

import com.employee.exceptions.*;
public class EmployeeDAO
{
public void add(Employee employee)throws InvalidEmployeeException
{
    try
    {
Connection connection;
connection=DBConnection.getConnection();
PreparedStatement preparedStatement;
ResultSet resultSet;

preparedStatement=connection.prepareStatement("select employee_gender from employee where employee_pancardnumber=?");
preparedStatement.setString(1,employee.getPanCardNumber());
 resultSet=preparedStatement.executeQuery();
if(resultSet.next())
    {
        preparedStatement.close();
        resultSet.close();
        connection.close();
        throw new InvalidEmployeeException("PANCard Number: "+employee.getPanCardNumber()+" exists");
    }
     resultSet.close();
preparedStatement.close();

preparedStatement=connection.prepareStatement("select employee_gender from employee where employee_aadharcardnumber=?");
preparedStatement.setString(1,employee.getAadharCardNumber());
 resultSet=preparedStatement.executeQuery();
if(resultSet.next())
    {
        preparedStatement.close();
        connection.close();
        resultSet.close();
        throw new InvalidEmployeeException("AadharCard Number: "+employee.getAadharCardNumber()+" exists");
    }
     resultSet.close();
preparedStatement.close();

preparedStatement=connection.prepareStatement("insert into employee(employee_name,employee_designation,employee_gender,employee_salary,employee_isindian,employee_pancardnumber,employee_aadharcardnumber) values(?,?,?,?,?,?,?) ", Statement.RETURN_GENERATED_KEYS);

preparedStatement.setString(1, employee.getEmployeeName());

preparedStatement.setString(2, employee.getDesignation());

preparedStatement.setString(3, employee.getGender());

preparedStatement.setDouble(4, employee.getSalary());

preparedStatement.setBoolean(5, employee.isIndian());

preparedStatement.setString(6, employee.getPanCardNumber());

preparedStatement.setString(7, employee.getAadharCardNumber());

int result = preparedStatement.executeUpdate();

if (result > 0) {
    ResultSet generatedKeys=preparedStatement.getGeneratedKeys();
    if(generatedKeys.next())
    {
        int employeeId=generatedKeys.getInt(1);
    System.out.println("Employee Added Successfully! with Id: "+employeeId);
    }
   
} else {
    System.out.println("Employee Not Added!");
}
resultSet.close();
preparedStatement.close();
connection.close();
    }catch(SQLException exception)
    {
        System.out.println(exception.getMessage());
    }

}
public void update(Employee employee) throws InvalidEmployeeException
{
    try
    {
        Connection connection = DBConnection.getConnection();
        PreparedStatement preparedStatement;
        ResultSet resultSet;

        // Check duplicate PAN Number (excluding current employee)
        preparedStatement = connection.prepareStatement(
            "SELECT employee_id FROM employee WHERE employee_pancardnumber=? AND employee_id!=?"
        );

        preparedStatement.setString(1, employee.getPanCardNumber());
        preparedStatement.setInt(2, employee.getEmployeeId());

        resultSet = preparedStatement.executeQuery();

        if(resultSet.next())
        {
            resultSet.close();
            preparedStatement.close();
            connection.close();

            throw new InvalidEmployeeException(
                "PAN Card Number: " + employee.getPanCardNumber() + " already exists"
            );
        }

        resultSet.close();
        preparedStatement.close();

        // Check duplicate Aadhaar Number (excluding current employee)
        preparedStatement = connection.prepareStatement(
            "SELECT employee_id FROM employee WHERE employee_aadharcardnumber=? AND employee_id!=?"
        );

        preparedStatement.setString(1, employee.getAadharCardNumber());
        preparedStatement.setInt(2, employee.getEmployeeId());

        resultSet = preparedStatement.executeQuery();

        if(resultSet.next())
        {
            resultSet.close();
            preparedStatement.close();
            connection.close();

            throw new InvalidEmployeeException(
                "Aadhar Card Number: " + employee.getAadharCardNumber() + " already exists"
            );
        }

        resultSet.close();
        preparedStatement.close();

        // Update Employee Details
        preparedStatement = connection.prepareStatement(
            "UPDATE employee SET employee_name=?, employee_designation=?, employee_gender=?, employee_salary=?, employee_isindian=?, employee_pancardnumber=?, employee_aadharcardnumber=? WHERE employee_id=?"
        );

        preparedStatement.setString(1, employee.getEmployeeName());
        preparedStatement.setString(2, employee.getDesignation());
        preparedStatement.setString(3, employee.getGender());
        preparedStatement.setDouble(4, employee.getSalary());
        preparedStatement.setBoolean(5, employee.isIndian());
        preparedStatement.setString(6, employee.getPanCardNumber());
        preparedStatement.setString(7, employee.getAadharCardNumber());
        preparedStatement.setInt(8, employee.getEmployeeId());

        int result = preparedStatement.executeUpdate();

        if(result > 0)
        {
            System.out.println("Employee Updated Successfully!");
        }
        else
        {
            throw new InvalidEmployeeException("Employee Not Found!");
        }

        preparedStatement.close();
        connection.close();

    }
    catch(SQLException exception)
    {
        System.out.println(exception.getMessage());
    }
}
public void delete(int employeeId) throws InvalidEmployeeException
{
    try
    {
        Connection connection = DBConnection.getConnection();

        PreparedStatement preparedStatement;

        preparedStatement = connection.prepareStatement(
            "SELECT employee_id FROM employee WHERE employee_id=?"
        );

        preparedStatement.setInt(1, employeeId);

        ResultSet resultSet = preparedStatement.executeQuery();

        if(!resultSet.next())
        {
            resultSet.close();
            preparedStatement.close();
            connection.close();

            throw new InvalidEmployeeException(
                "Employee ID: " + employeeId + " does not exist"
            );
        }

        resultSet.close();
        preparedStatement.close();


        preparedStatement = connection.prepareStatement(
            "DELETE FROM employee WHERE employee_id=?"
        );

        preparedStatement.setInt(1, employeeId);

        int result = preparedStatement.executeUpdate();

        if(result > 0)
        {
            System.out.println("Employee Deleted Successfully!");
        }
        else
        {
            System.out.println("Employee Not Deleted!");
        }

        preparedStatement.close();
        connection.close();

    }
    catch(SQLException exception)
    {
        System.out.println(exception.getMessage());
    }
}
public List<Employee> getAll() throws InvalidEmployeeException
{
    Connection connection;
    List<Employee> employees = new LinkedList<>();

    try
    {
        connection = DBConnection.getConnection();

        Statement statement = connection.createStatement();

        ResultSet resultSet = statement.executeQuery("SELECT * FROM employee");

        Employee employee;

        while(resultSet.next())
        {
            employee = new Employee();

            employee.setEmployeeId(resultSet.getInt("employee_id"));
            employee.setEmployeeName(resultSet.getString("employee_name"));
            employee.setDesignation(resultSet.getString("employee_designation"));
            employee.setGender(resultSet.getString("employee_gender"));
            employee.setSalary(resultSet.getDouble("employee_salary"));
            employee.setIndian(resultSet.getBoolean("employee_isindian"));
            employee.setPanCardNumber(resultSet.getString("employee_pancardnumber"));
            employee.setAadharCardNumber(resultSet.getString("employee_aadharcardnumber"));

            employees.add(employee);
        }

        resultSet.close();
        statement.close();
        connection.close();

        return employees;
    }
    catch(SQLException exception)
    {
        throw new InvalidEmployeeException(exception.getMessage());
    }
}
public Employee getByEmployeeId(int employeeId)throws InvalidEmployeeException
{
    Connection connection;
    PreparedStatement preparedStatement;
ResultSet resultSet;
    try
    {
       
        connection=DBConnection.getConnection();
        preparedStatement=connection.prepareStatement("select * from employee where employee_id=?");
        preparedStatement.setInt(1,employeeId);
        resultSet=preparedStatement.executeQuery();
        Employee employee;
        if(!resultSet.next())
        {
            resultSet.close();
            preparedStatement.close();
            connection.close();
throw new InvalidEmployeeException("Invalid EmployeeId: "+employeeId);
            
        }
        else
        {
            employee = new Employee();

            employee.setEmployeeId(resultSet.getInt("employee_id"));
            employee.setEmployeeName(resultSet.getString("employee_name"));
            employee.setDesignation(resultSet.getString("employee_designation"));
            employee.setGender(resultSet.getString("employee_gender"));
            employee.setSalary(resultSet.getDouble("employee_salary"));
            employee.setIndian(resultSet.getBoolean("employee_isindian"));
            employee.setPanCardNumber(resultSet.getString("employee_pancardnumber"));
            employee.setAadharCardNumber(resultSet.getString("employee_aadharcardnumber"));

        }
        resultSet.close();
        preparedStatement.close();
        connection.close();
return employee;
    }catch(SQLException exception)
{
    throw new InvalidEmployeeException(exception.getMessage());
}
}

}