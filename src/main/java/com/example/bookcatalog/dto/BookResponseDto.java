package com.example.bookcatalog.dto;

import lombok.Data;

@Data
public class BookResponseDto {
    private Long id;
    private String title;
    private Long authorId;
    private String authorName;
    private Integer publicationYear;
    private String isbn;
    private String description;
    private String genre;
    private Integer pageCount;
    private String publisher;
    private String language;
    private Double price;
}