package com.example.bookstore.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.example.bookstore.dto.BookRequest;
import com.example.bookstore.dto.BookResponse;
import com.example.bookstore.model.Book;

/**
 * MapStruct mapper for Book entity and DTOs.
 * Handles conversion between Book entity, BookRequest, and BookResponse.
 */
@Mapper(componentModel = "spring")
public interface BookMapper {
    
    /**
     * Convert BookRequest DTO to Book entity.
     * Note: authorId is not directly mapped; it should be resolved in the service layer.
     */
    @Mapping(target = "author", ignore = true)
    @Mapping(target = "id", ignore = true)
    Book toEntity(BookRequest dto);
    
    /**
     * Convert Book entity to BookResponse DTO.
     * Maps the author relationship to authorId in the response.
     */
    @Mapping(target = "authorId", source = "author.id")
    BookResponse toResponse(Book entity);
    
    /**
     * Convert Book entity to BookRequest DTO.
     */
    @Mapping(target = "authorId", source = "author.id")
    BookRequest toRequest(Book entity);
}
