package com.example.bookstore.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.bookstore.dto.StockRequest;
import com.example.bookstore.dto.StockResponse;
import com.example.bookstore.service.StockService;

/**
 * REST controller for Stock operations.
 */
@RestController
@RequestMapping("/api/v1/stock")
@RequiredArgsConstructor
public class StockController {

    private static final Logger log = LoggerFactory.getLogger(StockController.class);

    private final StockService stockService;

    @PutMapping("/{bookId}")
    public ResponseEntity<StockResponse> updateStock(@PathVariable("bookId") Long bookId,
                                                     @Valid @RequestBody StockRequest request) {
        log.info("PUT /api/v1/stock/{} - updateStock", bookId);
        StockResponse response = stockService.updateStock(bookId, request);
        return ResponseEntity.ok(response);
    }
}
