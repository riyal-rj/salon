package com.dev.microservice.salon.userService.controllers;

import com.dev.microservice.salon.userService.domain.entities.User;
import com.dev.microservice.salon.userService.domain.enums.UserRole;
import com.dev.microservice.salon.userService.domain.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @Autowired
    public UserRepository userRepositoryInst;

    public User createUser(){
        return null;
    }



    @GetMapping("/api/users")
    public User getUser(){
        User userInst= new User();
        userInst.setFullName("John Doe");
        userInst.setEmailId("john.doe@gmail.com");
        userInst.setPhoneNo("1234567890");
        userInst.setRole(UserRole.valueOf("CUSTOMER"));
        return userInst;
    }
}
