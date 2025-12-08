package com.example.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.bookstore.model.Author;

import java.util.Optional;

/**
 * Repository for Author entity.
 * Provides CRUD operations and custom queries for authors.
 */
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    
    /**
     * Find an author by name.
     */
    Optional<Author> findByName(String name);
}
