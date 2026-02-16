package com.webServicePart2.webServicePart2.controller;

import com.webServicePart2.webServicePart2.model.Version_1;
import com.webServicePart2.webServicePart2.model.Version_2;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Q5_A {
    @GetMapping(
            value = "/user",
            produces = "application/vnd.company.app-v1+json"
    )
    public Version_1 mimeV1(){
        return new Version_1("sakshi" , 8);


    }
    @GetMapping(
            value="/user",
            produces = "application/vnd.company.app-v2+json"
    )
    public Version_2 mimeV2(){
        return new Version_2(1 , "Sakshi" , "Punjbai bag" , "1234");
    }
}
