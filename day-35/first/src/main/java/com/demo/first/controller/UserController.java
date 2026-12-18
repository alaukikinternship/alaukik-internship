package com.demo.first.controller;

import com.demo.first.exception.InvalidUserException;
import com.demo.first.model.User;
import com.demo.first.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.ArrayList;
@RequestMapping("/user")
@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @PostMapping("/add")
    public ResponseEntity<String> add(@RequestBody User user)
    {
       int id=userService.add(user);
        return ResponseEntity.status(HttpStatus.CREATED).body("User Added with id: "+id);
    }
    @PutMapping("/update")
    public ResponseEntity<User> update(@RequestBody User user)
    {
        User newUser=userService.update(user);
        return ResponseEntity.status(HttpStatus.OK).body(newUser);
    }
    @PostMapping("/delete/{id}")
    public ResponseEntity<String> delete(@PathVariable("id") int id)
    {
userService.delete(id);

        return ResponseEntity.status(HttpStatus.OK).body("User Deleted");
    }

    @GetMapping("/getAllUser")
    public ResponseEntity<List<User>> getAllUser()
    {
return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUser());
    }
    @GetMapping("/getUserById/{id}")
    public ResponseEntity<User> getUserById(@PathVariable("id") int id)
    {
        User user=userService.getUserById(id);
        return ResponseEntity.status(HttpStatus.FOUND).body(user);
    }
  /*  @ExceptionHandler(IllegalArgumentException.class)
public ResponseEntity<List<String>>IllegalArgumentExceptionHandler(IllegalArgumentException exception)
{
    List<String>exceptionList=new ArrayList<>();
    exceptionList.add(exception.getMessage());
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(exceptionList);

}
@ExceptionHandler(InvalidUserException.class)
public ResponseEntity<List<String>>InvalidUserExceptionHandler(InvalidUserException invalidUserException)
{
    ArrayList<String>exceptionList=new ArrayList<>();
    exceptionList.add(invalidUserException.getMessage());
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(exceptionList);

}*/





}
