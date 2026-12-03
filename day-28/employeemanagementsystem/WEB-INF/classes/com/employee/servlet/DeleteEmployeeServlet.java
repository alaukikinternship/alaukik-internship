
package com.employee.servlet;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.*;

import com.employee.beans.*;
import com.employee.model.*;
import com.employee.service.*;
import com.employee.exceptions.*;

public class DeleteEmployeeServlet extends HttpServlet
{
    public void doPost(HttpServletRequest request,
                       HttpServletResponse response)
                       throws ServletException, IOException
    {
        RequestDispatcher requestDispatcher;

        try
        {
int id=Integer.parseInt(request.getParameter("id"));
            EmployeeService employeeService = new EmployeeService();

            employeeService.delete(id);

            request.setAttribute("message",
                                 "Employee deleted successfully!");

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
System.out.println(invalidEmployeeException.getMessage());

            requestDispatcher =
                request.getRequestDispatcher("deleteemployee.jsp");

            requestDispatcher.forward(request, response);
        }
    }
}
