package com.fevico.MedCare.controller;

import com.fevico.MedCare.model.User;
import com.fevico.MedCare.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clients")
public class AuthController {

    @Autowired
    private UserService userService;

    // Node equivalent: router.post('/create', ...)
    @PostMapping("/create")
    public User register(@RequestBody User user) {
        return userService.saveUser(user);
    }

    // Node equivalent: router.post('/login', ...)
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        return userService.verify(user);
    }

    // Node equivalent: router.get('/all', ...)
    @GetMapping("/all")
    public List<User> getAllUsers() {
        return userService.getUsers();
    }
}