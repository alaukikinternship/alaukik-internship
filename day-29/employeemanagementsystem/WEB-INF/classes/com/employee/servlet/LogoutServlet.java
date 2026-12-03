package com.employee.servlet;
import com.employee.dao.*;
import com.employee.beans.*;
import com.employee.exceptions.*;
import javax.servlet.http.*;
import com.employee.util.*;
import javax.servlet.*;
import java.io.*;
public class LogoutServlet extends HttpServlet
{
public void doGet(HttpServletRequest request,HttpServletResponse response)
{
RequestDispatcher requestDispatcher;
try
{
requestDispatcher=request.getRequestDispatcher("loginform.jsp");
requestDispatcher.forward(request,response);


}catch(Exception ii)
{
System.out.println(ii.getMessage());
}

}
}