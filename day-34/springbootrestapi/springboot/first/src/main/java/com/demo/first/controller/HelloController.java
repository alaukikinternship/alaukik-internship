package com.demo.first.controller;

import org.springframework.web.bind.annotation.GetMapping;
import com.demo.first.model.*;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/something")
    public String something()
    {
        System.out.println("Something Special is Happing");
        return "Hello World !";
    }
    @GetMapping("/user")
    public User getUser()
    {
        return new User(1,"Mohammad Mushef","nagorimushef@gmail.com");

    }


}
