
package com.employee.servlet;

import java.io.*;
import java.util.*;

import javax.servlet.*;
import javax.servlet.http.*;

import com.employee.beans.*;
import com.employee.service.*;
import com.employee.model.*;
import com.employee.exceptions.*;
public class EmployeeListServlet extends HttpServlet {

    @Override
    public void doGet(HttpServletRequest request,
                      HttpServletResponse response)
 {

        EmployeeService employeeService = new EmployeeService();
System.out.println("WhatEver");

        List<Employee> employees = employeeService.getAll();

        List<EmployeeBean> employeeBeans = new LinkedList<>();


        for (Employee employee : employees) {

            EmployeeBean employeeBean = new EmployeeBean();

            employeeBean.setId(employee.getEmployeeId());
            employeeBean.setName(employee.getEmployeeName());
            employeeBean.setDesignation(employee.getDesignation());
            employeeBean.setGender(employee.getGender());
            employeeBean.setSalary(employee.getSalary());
            employeeBean.setIsIndian(employee.isIndian());
            employeeBean.setPanCardNumber(employee.getPanCardNumber());
            employeeBean.setAadharCardNumber(employee.getAadharCardNumber());

            employeeBeans.add(employeeBean);
        }
        request.setAttribute("employeeBean", employeeBeans);

try
{       
 request.getRequestDispatcher("employeelist.jsp")
               .forward(request, response);
}catch(Exception exception)
{
System.out.println(exception.getMessage());
}

    }
}
