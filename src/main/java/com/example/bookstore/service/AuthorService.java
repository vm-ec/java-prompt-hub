package com.example.bookstore.service;

import java.util.Optional;

import com.example.bookstore.dto.AuthorRequest;
import com.example.bookstore.dto.AuthorResponse;

/**
 * Service interface for Author operations.
 */
public interface AuthorService {
    
    /**
     * Create a new author.
     */
    AuthorResponse createAuthor(AuthorRequest request);
    
    /**
     * Get an author by ID.
     */
    Optional<AuthorResponse> getAuthorById(Long id);
}
