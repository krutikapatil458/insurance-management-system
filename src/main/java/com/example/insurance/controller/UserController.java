package com.example.insurance.controller;



import com.example.insurance.entity.User;
import com.example.insurance.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService service;

    @PostMapping
    public User register(@Valid @RequestBody User user) {
        return service.register(user);
    }

    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }
}