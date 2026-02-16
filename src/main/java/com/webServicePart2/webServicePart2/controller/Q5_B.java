package com.webServicePart2.webServicePart2.controller;

import com.webServicePart2.webServicePart2.model.Version_1;
import com.webServicePart2.webServicePart2.model.Version_2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Q5_B {

    @GetMapping(value="/user" , params="Version=1")
    public Version_1 paramV1(){
        return new Version_1("sakshi" , 2);
    }

    @GetMapping(value = "/user" , params="version=2")
    public Version_2 paramV2(){
        return new Version_2(1 , "sonakshi" , "Punjbai bagh" , "1234");
    }
}
