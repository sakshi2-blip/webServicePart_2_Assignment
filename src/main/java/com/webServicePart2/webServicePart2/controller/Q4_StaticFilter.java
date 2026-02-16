package com.webServicePart2.webServicePart2.controller;

import com.webServicePart2.webServicePart2.model.User;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Q4_StaticFilter {

    @PostMapping("users/static")
    public User saveUserStatic(){
        return new User(1 , "Riya" , "RaniBagh" , "Hello1234");
    }



}
