
package com.employee.servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

import com.employee.beans.*;
import com.employee.model.*;
import com.employee.service.*;
import com.employee.exceptions.*;

public class UpdateEmployeeServlet extends HttpServlet
{
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response)
                       throws ServletException, IOException
    {
        RequestDispatcher requestDispatcher;

        try
        {
            EmployeeBean employeeBean =
                (EmployeeBean)request.getAttribute("employeeBean");

            Employee employee = new Employee();
	employee.setEmployeeId(employeeBean.getId());	
            employee.setEmployeeName(employeeBean.getName());
            employee.setDesignation(employeeBean.getDesignation());
            employee.setGender(employeeBean.getGender());
            employee.setSalary(employeeBean.getSalary());
            employee.setIndian(employeeBean.getIsIndian());
            employee.setPanCardNumber(employeeBean.getPanCardNumber());
            employee.setAadharCardNumber(employeeBean.getAadharCardNumber());

            EmployeeService employeeService = new EmployeeService();

            employeeService.update(employee);

            request.setAttribute("message",
                                 "Employee updated successfully!");

            requestDispatcher =
                request.getRequestDispatcher("success.jsp");

            requestDispatcher.forward(request, response);
        }
        catch(InvalidEmployeeException invalidEmployeeException)
        {
            ErrorBean errorBean=new ErrorBean();
            errorBean.setErrorMessage(invalidEmployeeException.getMessage());
            request.setAttribute("errorBean",
                                 errorBean);

            requestDispatcher =
                request.getRequestDispatcher("updateemployee.jsp");

            requestDispatcher.forward(request, response);
        }
    }
}
