package com.example.order_service;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MessageController {

    private final CustomProperties properties;

    public MessageController(CustomProperties properties) {
        this.properties = properties;
    }

    @GetMapping("/message")
    public String message() {
        return properties.getMessage();
    }
}

