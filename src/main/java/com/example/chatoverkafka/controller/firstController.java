package com.example.chatoverkafka.controller;

import com.example.chatoverkafka.service.GreetingService;
import com.example.chatoverkafka.model.Book;
import com.example.chatoverkafka.repository.BookRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class firstController {

    private GreetingService greetingService;


    public firstController(GreetingService greetingService) {
        this.greetingService = greetingService;
    }

    @GetMapping("/hello")
    public String msg() {
        return greetingService.sayHi();
    }


}
