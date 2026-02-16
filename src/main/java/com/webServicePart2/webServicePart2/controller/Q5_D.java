package com.webServicePart2.webServicePart2.controller;

import com.webServicePart2.webServicePart2.model.Version_1;
import com.webServicePart2.webServicePart2.model.Version_2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Q5_D {
    @GetMapping(value="/user" , headers = "X-API-VERSION=1")
    public Version_1 headerV1(){
        return new Version_1("Saksh" , 5);
    }
    @GetMapping(value = "/user" , headers="X-API-VERSION=2")
    public Version_2 headerV2(){
        return new Version_2(7, "Sakshi" , "Punjabi bagh" , "1234");
    }
}
