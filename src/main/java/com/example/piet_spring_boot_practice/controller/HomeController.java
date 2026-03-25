package com.example.piet_spring_boot_practice.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController
{
    @RequestMapping("/")
    public String hello()
    {
        return "Hello User";
    }

    @RequestMapping("/welcome")
    public String welcomeMessage()
    {
        return "Welcome to Poornima Institute";
    }
}
