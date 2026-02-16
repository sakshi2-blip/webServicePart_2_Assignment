package com.webServicePart2.webServicePart2.controller;

import com.webServicePart2.webServicePart2.model.Version_1;
import com.webServicePart2.webServicePart2.model.Version_2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Q5_C {

    @GetMapping("/v1/user")
    public Version_1 getUserV1(){
        return new Version_1("Sakshi" , 1);
    }
    @GetMapping("/v2/user")
    public Version_2 getUserV2(){
        return new Version_2(1 , "sakshi", "rani bagh" , "1234");
    }
}
