package com.medilogitech.be;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/hello_test")
    public String hello() {
        return "Hello, Spring Boot!";
    }
}