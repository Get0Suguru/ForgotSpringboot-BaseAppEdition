package com.example.chatoverkafka.controller;

import com.example.chatoverkafka.dto.BookReqDTO;
import com.example.chatoverkafka.model.Book;
import com.example.chatoverkafka.repository.AuthorRepository;
import com.example.chatoverkafka.repository.BookRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class BookController {

    private BookRepository bookRepository;
    private AuthorRepository authorRepository;

    public BookController(BookRepository bookRepository, AuthorRepository authorRepository) {
        this.bookRepository = bookRepository;
        this.authorRepository = authorRepository;
    }

    @GetMapping("/books")
    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    @PostMapping("/addBook")
    public String addBook(@RequestBody BookReqDTO book){
        Book bookToSave = new Book(null, book.getTitle(), authorRepository.findById(book.getAuthorId()).get());
        bookRepository.save(bookToSave);
        return "book added successfully";
    }

    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable String id){
        return bookRepository.findById(id).orElse(null);
    }


    @DeleteMapping("/books/{id}")
    public String deleteBook(@PathVariable String id){
        bookRepository.deleteById(id);
        return "Book deleted successfully";
    }

    @PutMapping("/books/{id}")
    public String updateBook(@PathVariable Long id, @RequestBody Book book){
        bookRepository.save(book);
        return "Book updated successfully";
    }
}
