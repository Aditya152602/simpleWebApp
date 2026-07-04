package com.example.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
//    @ResponseBody
    public String greet(){
        return"Welcome to the web world!";
    }


    @RequestMapping("/about")
    public String about(){
        return "Loading...";
    }

}
