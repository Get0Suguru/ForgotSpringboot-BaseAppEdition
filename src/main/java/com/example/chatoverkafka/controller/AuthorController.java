package com.example.chatoverkafka.controller;

import com.example.chatoverkafka.model.Author;
import com.example.chatoverkafka.repository.AuthorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AuthorController {
    @Autowired
    AuthorRepository authorRepository;

    @GetMapping("/authors")
    public List<Author> getAllAuthors(){
        return authorRepository.findAll();
    }

    @GetMapping("/authors/{id}")
    public Author getAuthorById(@PathVariable String id){
        return authorRepository.findById(id).get();
    }

    @PostMapping("/addAuthor")
    public String addAuthor(@RequestBody Author author){
        authorRepository.save(author);
        return "Author added successfully";
    }

    @DeleteMapping("/authors/{id}")
    public String deleteAuthor(@PathVariable String id){
        authorRepository.deleteById(id);
        return "Author deleted successfully";
    }

    @PutMapping("/authors/{id}")
    public String updateAuthor(@PathVariable Long id, @RequestBody Author author){
        authorRepository.save(author);
        return "Author updated successfully";
    }
}
