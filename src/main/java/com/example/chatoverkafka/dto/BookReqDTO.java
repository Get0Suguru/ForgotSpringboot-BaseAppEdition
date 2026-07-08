package com.example.chatoverkafka.dto;

import lombok.Data;

// Create a quick class inside your project named BookRequest.java
@Data
public class BookReqDTO {
    private String title;
    private String authorId; // Just the ID!
}
