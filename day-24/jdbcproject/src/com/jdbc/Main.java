package com.jdbc;
import java.sql.*;
public class Main
{
public static void main(String gg[])
{
try
{
Connection connection=JdbcConnection.getJdbcConnection();
PreparedStatement preparedStatement=connection.prepareStatement("insert into employee (employee_name,employee_email,employee_designation,employee_salary) values(?,?,?,?)");
preparedStatement.setString(1,"Abdullah Abbasi");
preparedStatement.setString(2,"a@gmail.com");
preparedStatement.setString(3,"c++ developer");
preparedStatement.setInt(4,40000);
int result=preparedStatement.executeUpdate();
System.out.println("Employee Inserted :"+result);


preparedStatement.close();
connection.close();















}catch(SQLException sqlException)
{
System.out.println(sqlException.getMessage());
}
}
}