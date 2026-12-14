package com.cookieClicker.backend.controller;


import com.cookieClicker.backend.model.User;
import com.cookieClicker.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    private final UserService userService;

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }

    @GetMapping("/api/users")
    public Iterable<User> getUsers(){
        return userService.getAllUser();
    }
}
