package com.example.chatoverkafka.repository;

import com.example.chatoverkafka.model.Author;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface AuthorRepository extends MongoRepository<Author, String> {
}
