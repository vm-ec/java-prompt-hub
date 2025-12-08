package com.example.bookstore.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bookstore.dto.BookRequest;
import com.example.bookstore.dto.BookResponse;
import com.example.bookstore.exception.ResourceNotFoundException;
import com.example.bookstore.mapper.BookMapper;
import com.example.bookstore.model.Author;
import com.example.bookstore.model.Book;
import com.example.bookstore.repository.AuthorRepository;
import com.example.bookstore.repository.BookRepository;
import com.example.bookstore.service.BookService;

import java.util.Optional;

/**
 * Implementation of BookService.
 * Handles business logic for book operations.
 */
@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class BookServiceImpl implements BookService {
    
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;
    private final BookMapper bookMapper;
    
    @Override
    public BookResponse createBook(BookRequest request) {
        log.info("Creating book with title: {} and author ID: {}", request.getTitle(), request.getAuthorId());
        
        // Verify author exists
        Author author = authorRepository.findById(request.getAuthorId())
                .orElseThrow(() -> new ResourceNotFoundException("Author not found with ID: " + request.getAuthorId()));
        
        // Create and save book
        Book book = Book.builder()
                .title(request.getTitle())
                .genre(request.getGenre())
                .price(request.getPrice())
                .author(author)
                .build();
        
        Book savedBook = bookRepository.save(book);
        log.info("Book created with ID: {}", savedBook.getId());
        return bookMapper.toResponse(savedBook);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<BookResponse> getBookById(Long id) {
        log.info("Fetching book with ID: {}", id);
        return bookRepository.findById(id).map(bookMapper::toResponse);
    }
}
