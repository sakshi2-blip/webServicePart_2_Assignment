package com.webServicePart2.webServicePart2.controller;


import com.webServicePart2.webServicePart2.model.Version_1;
import com.webServicePart2.webServicePart2.model.Version_2;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/users")
public class Q6 {
    @GetMapping("/users/{id}")
    public EntityModel<Version_1> getUser(@PathVariable int id){
        Version_1 user = new Version_1( "Kripa" , 10);
        EntityModel<Version_1>model = EntityModel.of(user);

        model.add(linkTo(methodOn(this.getClass())
                .getAllUsers()).withRel("all-users"));
        return model;
    }


    @GetMapping
    public List<Version_1> getAllUsers(){
        return List.of(
                new Version_1("Sakshi" , 1),
                new Version_1("Ritika" , 2)
        );
    }
}
