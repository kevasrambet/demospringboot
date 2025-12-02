package com.example.demospringbot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HelloController {


    @GetMapping("/home.html")
    public String home(){
    return "home.html";
    }
}