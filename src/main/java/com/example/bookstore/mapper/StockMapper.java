package com.example.bookstore.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.bookstore.dto.StockRequest;
import com.example.bookstore.dto.StockResponse;
import com.example.bookstore.model.Stock;

/**
 * MapStruct mapper for Stock entity and DTOs.
 * Handles conversion between Stock entity, StockRequest, and StockResponse.
 */
@Mapper(componentModel = "spring")
public interface StockMapper {
    
    /**
     * Convert StockRequest DTO to Stock entity.
     * Note: book reference is not mapped; it should be resolved in the service layer.
     */
    @Mapping(target = "book", ignore = true)
    @Mapping(target = "id", ignore = true)
    Stock toEntity(StockRequest dto);
    
    /**
     * Convert Stock entity to StockResponse DTO.
     * Maps the book reference to bookId in the response.
     */
    @Mapping(target = "bookId", source = "book.id")
    StockResponse toResponse(Stock entity);
    
    /**
     * Convert Stock entity to StockRequest DTO.
     */
    StockRequest toRequest(Stock entity);
}
