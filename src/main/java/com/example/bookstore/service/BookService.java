package com.example.bookstore.service;

import java.util.Optional;

import com.example.bookstore.dto.BookRequest;
import com.example.bookstore.dto.BookResponse;

/**
 * Service interface for Book operations.
 */
public interface BookService {
    
    /**
     * Create a new book.
     */
    BookResponse createBook(BookRequest request);
    
    /**
     * Get a book by ID.
     */
    Optional<BookResponse> getBookById(Long id);
}
