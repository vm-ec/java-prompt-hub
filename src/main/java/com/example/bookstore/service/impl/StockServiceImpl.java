package com.example.bookstore.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bookstore.dto.StockRequest;
import com.example.bookstore.dto.StockResponse;
import com.example.bookstore.exception.ResourceNotFoundException;
import com.example.bookstore.mapper.StockMapper;
import com.example.bookstore.model.Book;
import com.example.bookstore.model.Stock;
import com.example.bookstore.repository.BookRepository;
import com.example.bookstore.repository.StockRepository;
import com.example.bookstore.service.StockService;

import java.util.Optional;

/**
 * Implementation of StockService.
 * Handles business logic for stock operations.
 */
@Service
@Transactional
@RequiredArgsConstructor
@Slf4j
public class StockServiceImpl implements StockService {
    
    private final StockRepository stockRepository;
    private final BookRepository bookRepository;
    private final StockMapper stockMapper;
    
    @Override
    public StockResponse updateStock(Long bookId, StockRequest request) {
        log.info("Updating stock for book ID: {} with quantity: {}", bookId, request.getQuantity());
        
        // Verify book exists
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + bookId));
        
        // Find existing stock or create new
        Stock stock = stockRepository.findByBookId(bookId)
                .orElseGet(() -> Stock.builder().book(book).build());
        
        stock.setQuantity(request.getQuantity());
        Stock savedStock = stockRepository.save(stock);
        log.info("Stock updated with ID: {}", savedStock.getId());
        return stockMapper.toResponse(savedStock);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Optional<StockResponse> getStockByBookId(Long bookId) {
        log.info("Fetching stock for book ID: {}", bookId);
        return stockRepository.findByBookId(bookId).map(stockMapper::toResponse);
    }
}
