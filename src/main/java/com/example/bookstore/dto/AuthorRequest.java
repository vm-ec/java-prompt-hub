package com.example.bookstore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthorRequest {
    
    @NotBlank(message = "Author name cannot be blank")
    private String name;
    
    @Size(max = 100, message = "Country must not exceed 100 characters")
    private String country;
}
