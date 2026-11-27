package com.thinking.machines.servlet;
import com.thinking.machines.dbconnection.*;
import com.thinking.machines.exceptions.*;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.thinking.machines.dao.*;
public class LoginServlet extends HttpServlet
{
    public void doPost(HttpServletRequest request, HttpServletResponse response)
    {
        String username=request.getParameter("username");
        String password=request.getParameter("password");
        LoginDAO loginDAO=new LoginDAO();
        try
        {
        boolean valid=loginDAO.validateUser(username,password);
        if(valid)
        {
            response.sendRedirect("success.jsp");

        }else
        {
response.sendRedirect("error.jsp");
        }

        }catch(InvalidLoginException loginException)
        {
            System.out.println(loginException.getMessage());
        }catch(IOException ioException)
{
System.out.println(ioException.getMessage());
try
{
response.sendRedirect("error.jsp");
 }catch(IOException ii)
{
System.out.println(ii.getMessage());
}
}

    }
}