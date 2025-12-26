package com.example.bookcatalog.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class BookDto {
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 1, max = 255, message = "Title must be between 1 and 255 characters")
    private String title;

    @NotNull(message = "Author ID is required")
    private Long authorId;

    @NotNull(message = "Publication year is required")
    @Min(value = 1000, message = "Publication year must be greater than 1000")
    @Max(value = 2100, message = "Publication year must be less than 2100")
    private Integer publicationYear;

    @NotBlank(message = "ISBN is required")
    @Pattern(regexp = "^(\\d{10}|\\d{13})$", message = "ISBN must be 10 or 13 digits")
    private String isbn;

    @Size(max = 2000, message = "Description cannot exceed 2000 characters")
    private String description;

    private String genre;

    @NotNull(message = "Page count is required")
    @Min(value = 1, message = "Page count must be at least 1")
    private Integer pageCount;

    private String publisher;

    private String language = "English";

    @PositiveOrZero(message = "Price cannot be negative")
    private Double price;
}