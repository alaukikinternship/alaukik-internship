package com.demo.first.service;

import com.demo.first.exception.InvalidUserException;
import com.demo.first.model.User;
import com.demo.first.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.io.*;
import com.demo.first.repository.*;
@Service
public class UserService {
    private UserRepository userRepository;
    @Autowired
    public UserService(UserRepository userRepository)
    {
        this.userRepository=userRepository;
    }

private final Logger logger= LoggerFactory.getLogger(UserService.class);
    public int add(User user)
{


    User newUser=userRepository.save(user);
System.out.println(newUser.getId());
    return newUser.getId();
}
public User update(User user)
{

    if(!userRepository.existsById(user.getId()))throw new InvalidUserException("Invalid UserId: "+user.getId());
   User updatedUser=userRepository.save(user);
   return updatedUser;
}
public void delete(int id)
{
    if(!userRepository.existsById(id))throw new InvalidUserException("Invalid UserId: "+id);
Optional<User> optional=userRepository.findById(id);
User user=optional.get();

userRepository.delete(user);
}
    public List<User> getAllUser()
    {
if(userRepository.count()==0) throw new InvalidUserException("No Records");

return userRepository.findAll();
    }
    public User getUserById(int id)
    {
        if(!userRepository.existsById(id))throw new InvalidUserException("Invalid UserId: "+id);
        Optional<User> optional=userRepository.findById(id);
        return optional.get();
    }

}
