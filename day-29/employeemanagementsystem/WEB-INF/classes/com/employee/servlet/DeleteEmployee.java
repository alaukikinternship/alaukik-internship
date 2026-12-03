
package com.employee.servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

import com.employee.beans.*;
import com.employee.model.*;
import com.employee.service.*;
import com.employee.exceptions.*;

public class DeleteEmployee extends HttpServlet
{
    public void doGet(HttpServletRequest request,
                       HttpServletResponse response)
                       throws ServletException, IOException
    {
        RequestDispatcher requestDispatcher;

        try
        {
int id=Integer.parseInt(request.getParameter("id"));
System.out.println(id);
            
            Employee employee = new Employee();
 EmployeeService employeeService = new EmployeeService();

            Employee emp=employeeService.getByEmployeeId(id);
EmployeeBean employeeBean=new EmployeeBean();

		employeeBean.setId(emp.getEmployeeId());
            employeeBean.setName(emp.getEmployeeName());
            employeeBean.setDesignation(emp.getDesignation());
            employeeBean.setGender(emp.getGender());
            employeeBean.setSalary(emp.getSalary());
            employeeBean.setIsIndian(emp.isIndian());
            employeeBean.setPanCardNumber(emp.getPanCardNumber());
            employeeBean.setAadharCardNumber(emp.getAadharCardNumber());

           
            request.setAttribute("employeeBean",employeeBean);

            requestDispatcher =
                request.getRequestDispatcher("deleteemployee.jsp");

            requestDispatcher.forward(request, response);
        }
        catch(InvalidEmployeeException invalidEmployeeException)
        {
 System.out.println(invalidEmployeeException.getMessage());           
}
    }
}
