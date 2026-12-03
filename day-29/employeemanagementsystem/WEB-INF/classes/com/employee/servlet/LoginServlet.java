package com.employee.servlet;
import com.employee.dao.*;
import com.employee.beans.*;
import com.employee.exceptions.*;
import javax.servlet.http.*;
import com.employee.util.*;
import javax.servlet.*;
import java.io.*;
public class LoginServlet extends HttpServlet
{
public void doPost(HttpServletRequest request,HttpServletResponse response)
{
LoginBean loginBean=(LoginBean)request.getAttribute("loginBean");
String username=loginBean.getUsername();
String password=loginBean.getPassword();
System.out.println(username);
System.out.println(password);
LoginDAO loginDAO=new LoginDAO();
RequestDispatcher requestDispatcher;
try
{
boolean validEmployee=loginDAO.validateUser(username,password);
if(validEmployee)
{
 requestDispatcher=request.getRequestDispatcher("deshboard.jsp");

requestDispatcher.forward(request,response);
}else 
{
ErrorBean errorBean=new ErrorBean();
errorBean.setErrorMessage("Invalid username or password");

request.setAttribute("loginBean",loginBean);
request.setAttribute("errorBean",errorBean);
 requestDispatcher=request.getRequestDispatcher("loginform.jsp");
requestDispatcher.forward(request,response);
}
}catch(InvalidEmployeeException exception)
{
requestDispatcher=request.getRequestDispatcher("errorpage.jsp");
try
{
requestDispatcher.forward(request,response);
}catch(Exception ii)
{
System.out.println(ii.getMessage());
}
}catch(IOException ioException)
{
System.out.println(ioException.getMessage());
}catch(Exception ee)
{
System.out.println(ee.getMessage());
}
}
}