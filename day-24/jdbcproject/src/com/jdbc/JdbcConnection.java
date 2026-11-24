package com.jdbc;
import java.sql.*;
public class JdbcConnection
{
private JdbcConnection()
{
}
public static Connection connection;
public static Connection getJdbcConnection()
{
try
{
Class.forName("com.mysql.cj.jdbc.Driver");
connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db","root","root");
}catch(Exception exception)
{
exception.printStackTrace();
}
return connection;
}
}