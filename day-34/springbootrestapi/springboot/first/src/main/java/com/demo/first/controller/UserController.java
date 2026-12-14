package com.demo.first.controller;

import com.demo.first.model.User;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.ArrayList;
@RequestMapping("/user")
@RestController
public class UserController {
    private Map<Integer,User>userMap=new HashMap<>();
    @PostMapping("/add")
    public String add(@RequestBody User user)
    {
        if(userMap.containsKey(user.getId())) return "User Id Already Exists";
        userMap.put(user.getId(),user);
        return "User Added";
    }
    @PutMapping("/update")
    public String update(@RequestBody User user)
    {
        if(!userMap.containsKey(user.getId()))return "invalid UserId";
        userMap.put(user.getId(),user);
        return "userUpdated";
    }
    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id)
    {
        if(!userMap.containsKey(id))return "Invalid UserId";
        userMap.remove(id);
        return "User Deleted";
    }

    @GetMapping("/getAllUser")
    public List<User> getAllUser()
    {
        return new ArrayList<User>(userMap.values());
    }
    @GetMapping("/getUserById/{id}")
    public User getUserById(@PathVariable("id") int id)
    {
        return userMap.get(id);
    }




}
