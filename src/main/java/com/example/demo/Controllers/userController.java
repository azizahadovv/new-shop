package com.example.demo.Controllers;


import org.springframework.web.bind.annotation.GetMapping;

public class userController {
    @GetMapping
    public userController getUser() {
        return new userController();
    }
}
