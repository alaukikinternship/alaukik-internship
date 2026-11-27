package com.thinking.machines.dbconnection;
import java.sql.*;
public class DBConnection
{
private DBConnection()
{
}
    public static Connection connection;
    public static Connection getConnection()
    {
        try
        {
        Class.forName("com.mysql.cj.jdbc.Driver");
        connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db","root","root");
        }catch(Exception exception)
        {
            System.out.println(exception.getMessage());
        }
    return connection;
    }
    

}