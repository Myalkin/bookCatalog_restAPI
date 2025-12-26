package com.example.bookcatalog.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class ReviewDto {
    private Long id;

    @NotNull(message = "Book ID is required")
    private Long bookId;

    @NotBlank(message = "Reviewer name is required")
    @Size(min = 1, max = 100, message = "Reviewer name must be between 1 and 100 characters")
    private String reviewerName;

    @NotBlank(message = "Content is required")
    @Size(min = 1, max = 2000, message = "Content must be between 1 and 2000 characters")
    private String content;

    @NotNull(message = "Rating is required")
    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 5, message = "Rating must be at most 5")
    private Integer rating;
}