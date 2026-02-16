package com.webServicePart2.webServicePart2.controller;


import com.webServicePart2.webServicePart2.UserService;
import com.webServicePart2.webServicePart2.model.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;



@RestController
@RequestMapping("/users")

@Tag(name="User API" , description="operations related to User management")
public class Q2_UserController {
    private final UserService service;
    private List<User> users = new ArrayList<>();

    public Q2_UserController(UserService service){
        this.service = service;
    }
    @Operation(
            summary = "create user",
            description = "saves a new user in the system"
    )

    @PostMapping(
            consumes = MediaType.APPLICATION_XML_VALUE,
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public User createUser(@RequestBody User user){
        return service.add(user);
    }


    @Operation(
            summary = "get all users",
            description = "returns all users"
    )

    @GetMapping(
            produces=MediaType.APPLICATION_XML_VALUE
    )
    public List<User> getUsers(){
        return service.findAll();
    }

    @Operation(
            summary = "delete user",
            description = "remove a user"
    )
    @DeleteMapping("/{index}")
    public String delete(@PathVariable int index){
        users.remove(index);
        return "removed successfully";
    }




}
