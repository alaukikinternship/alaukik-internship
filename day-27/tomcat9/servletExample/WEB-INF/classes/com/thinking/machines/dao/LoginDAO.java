package com.thinking.machines.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.*;


import com.thinking.machines.dbconnection.*;
import com.thinking.machines.exceptions.*;
public class LoginDAO
{
    public boolean validateUser(String userName,String password)throws InvalidLoginException
    {
        Connection connection;
        ResultSet resultSet;
        PreparedStatement preparedStatement;
        try
        {
            connection=DBConnection.getConnection();
            preparedStatement=connection.prepareStatement("select username from login where username=?");
            preparedStatement.setString(1,userName);
            resultSet=preparedStatement.executeQuery();
            if(resultSet.next()==false)
            {
                resultSet.close();
                preparedStatement.close();
                connection.close();
return false;
            }
            resultSet.close();
            preparedStatement.close();

preparedStatement=connection.prepareStatement("select password from login where password=?");
            preparedStatement.setString(1,password);
            resultSet=preparedStatement.executeQuery();
            if(resultSet.next()==false)
            {
                resultSet.close();
                preparedStatement.close();
                connection.close();
return false;
            }
            resultSet.close();
            preparedStatement.close();
            connection.close();
            return true;

            
        }catch(SQLException exception)
        {
            throw new InvalidLoginException(exception.getMessage());


        }

    }
}
