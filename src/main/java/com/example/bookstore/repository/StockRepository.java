package com.example.bookstore.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.bookstore.model.Stock;

import java.util.Optional;

/**
 * Repository for Stock entity.
 * Provides CRUD operations and custom queries for stock records.
 */
@Repository
public interface StockRepository extends JpaRepository<Stock, Long> {
    
    /**
     * Find stock record by book ID.
     */
    Optional<Stock> findByBookId(Long bookId);
}
