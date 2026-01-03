package com.example.springbootproject.service;

import com.example.springbootproject.model.User;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private User user;
    private List<User> userList = new ArrayList<>();

    public List<User> CreateUser(@RequestBody User user) {
        User beny = new User(1234, "Beny", 26);
        User abi = new User(2234, "Abi", 25);
        userList.add(beny);
        userList.add(abi);
        return userList;
    }

    public List<User> showAllUser() {
        return userList;
    }
}