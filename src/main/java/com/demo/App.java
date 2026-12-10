package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class App {

    public static void main(String[] args) {
        SpringApplication.run(App.class, args);
    }

    @GetMapping("/")
    public String home() {
        return "Hello Prathmesh! Welcome to CloudWake DevOps Learning Day 25 with new things.";
    }

    @GetMapping("/version")
    public String version() {
        return "Application Version 1.0";
    }
}
