package com.devops.helloworld;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
public class HelloController {
    
    @Autowired
    private MessageRepository messageRepository;
    
    @GetMapping("/")
    public String home() {
        return "Welcome to DevOps Hello World Application!";
    }
    
    @GetMapping("/hello")
    public String hello() {
        return "Hello World from Spring Boot!";
    }
    
    @PostMapping("/messages")
    public Message createMessage(@RequestBody Message message) {
        return messageRepository.save(message);
    }
    
    @GetMapping("/messages")
    public List<Message> getAllMessages() {
        return messageRepository.findAll();
    }
    
}