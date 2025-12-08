package com.example.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.bookstore.model.Book;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Book entity.
 * Provides CRUD operations and custom queries for books.
 */
@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    
    /**
     * Find all books by a specific author.
     */
    List<Book> findByAuthorId(Long authorId);
    
    /**
     * Find a book by title and author ID.
     */
    Optional<Book> findByTitleAndAuthorId(String title, Long authorId);
}
