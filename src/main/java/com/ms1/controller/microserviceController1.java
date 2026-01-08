package com.ms1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class microserviceController1 {
    @GetMapping("/message")
    public String getdata(){
        return "i am from microservice1";
    }
}
