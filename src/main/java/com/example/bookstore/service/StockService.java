package com.example.bookstore.service;

import java.util.Optional;

import com.example.bookstore.dto.StockRequest;
import com.example.bookstore.dto.StockResponse;

/**
 * Service interface for Stock operations.
 */
public interface StockService {
    
    /**
     * Update stock for a book.
     */
    StockResponse updateStock(Long bookId, StockRequest request);
    
    /**
     * Get stock by book ID.
     */
    Optional<StockResponse> getStockByBookId(Long bookId);
}
