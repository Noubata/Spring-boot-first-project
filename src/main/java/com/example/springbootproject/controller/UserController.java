package com.example.springbootproject.controller;

import com.example.springbootproject.model.User;
import com.example.springbootproject.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class UserController {
    private UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping
    public void addUser(@RequestBody User user) {
        userService.CreateUser(user);
    }
    @GetMapping
    public List<User> showUsers(){
        return userService.showAllUser();
    }
}
