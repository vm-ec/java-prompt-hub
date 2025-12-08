package com.example.bookstore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BookRequest {
    
    @NotBlank(message = "Book title cannot be blank")
    private String title;
    
    @Size(max = 100, message = "Genre must not exceed 100 characters")
    private String genre;
    
    @NotNull(message = "Book price cannot be null")
    @PositiveOrZero(message = "Book price must be zero or positive")
    private Double price;
    
    @NotNull(message = "Author ID cannot be null")
    private Long authorId;
}
