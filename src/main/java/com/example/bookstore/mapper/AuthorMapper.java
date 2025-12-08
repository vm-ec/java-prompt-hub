package com.example.bookstore.mapper;

import org.mapstruct.Mapper;

import com.example.bookstore.dto.AuthorRequest;
import com.example.bookstore.dto.AuthorResponse;
import com.example.bookstore.model.Author;

/**
 * MapStruct mapper for Author entity and DTOs.
 * Handles conversion between Author entity, AuthorRequest, and AuthorResponse.
 */
@Mapper(componentModel = "spring")
public interface AuthorMapper {
    
    /**
     * Convert AuthorRequest DTO to Author entity.
     */
    Author toEntity(AuthorRequest dto);
    
    /**
     * Convert Author entity to AuthorResponse DTO.
     */
    AuthorResponse toResponse(Author entity);
    
    /**
     * Convert Author entity to AuthorRequest DTO.
     */
    AuthorRequest toRequest(Author entity);
}
