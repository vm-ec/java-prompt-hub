package com.example.bookstore.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bookstore.dto.AuthorRequest;
import com.example.bookstore.dto.AuthorResponse;
import com.example.bookstore.mapper.AuthorMapper;
import com.example.bookstore.model.Author;
import com.example.bookstore.repository.AuthorRepository;
import com.example.bookstore.service.AuthorService;

import java.util.Optional;

/**
 * Implementation of AuthorService.
 * Handles business logic for author operations.
 */
@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class AuthorServiceImpl implements AuthorService {
    
    private final AuthorRepository authorRepository;
    private final AuthorMapper authorMapper;
    
    @Override
    public AuthorResponse createAuthor(AuthorRequest request) {
        log.info("Creating author with name: {}", request.getName());
        Author author = authorMapper.toEntity(request);
        Author savedAuthor = authorRepository.save(author);
        log.info("Author created with ID: {}", savedAuthor.getId());
        return authorMapper.toResponse(savedAuthor);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<AuthorResponse> getAuthorById(Long id) {
        log.info("Fetching author with ID: {}", id);
        return authorRepository.findById(id).map(authorMapper::toResponse);
    }
}
