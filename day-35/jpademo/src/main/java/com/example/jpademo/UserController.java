package com.example.jpademo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;
    @PostMapping("/add")
    public User addUser(@RequestBody User user)
    {
        System.out.println("Some thing");
       User newUser=userService.addUser(user);
    return newUser;
    }
    @GetMapping("/getAllUser")
public List<User>getAllUser()
{
    return userService.getAllUser();
}

}
