package com.example.jpademo;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class UserService {
    UserRepository userRepository;
    public UserService(UserRepository userRepository)
    {
        this.userRepository=userRepository;
    }

    public User addUser(User user)
    {
User newUser=userRepository.save(user);
return newUser;
    }
    public List<User> getAllUser()
    {
        return userRepository.findAll();
    }


}
