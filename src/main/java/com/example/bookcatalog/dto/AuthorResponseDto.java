package com.example.bookcatalog.dto;

import lombok.Data;
import java.util.List;

@Data
public class AuthorResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String biography;
    private List<BookSimpleDto> books; // Только ID и название книг
}

@Data
class BookSimpleDto {
    private Long id;
    private String title;
}