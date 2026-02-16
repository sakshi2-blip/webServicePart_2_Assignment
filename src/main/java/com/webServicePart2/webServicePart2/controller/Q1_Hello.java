package com.webServicePart2.webServicePart2.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
public class Q1_Hello {
    @Autowired
    private MessageSource messageSource;
    @GetMapping("/hello")
    public String hel(@RequestParam String username , Locale locale){
        return messageSource.getMessage(
                "hello.message",
                new Object[]{username},
                locale
        );
    }


}
