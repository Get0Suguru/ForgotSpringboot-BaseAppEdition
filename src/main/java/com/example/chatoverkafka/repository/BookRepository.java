package com.example.chatoverkafka.repository;

import com.example.chatoverkafka.model.Book;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BookRepository extends MongoRepository<Book, String> {
}
