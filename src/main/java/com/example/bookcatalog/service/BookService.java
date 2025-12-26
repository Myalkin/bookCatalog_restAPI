package com.example.bookcatalog.service;

import com.example.bookcatalog.dto.BookDto;
import com.example.bookcatalog.entity.Author;
import com.example.bookcatalog.entity.Book;
import com.example.bookcatalog.exception.BookNotFoundException;
import com.example.bookcatalog.repository.AuthorRepository;
import com.example.bookcatalog.repository.BookRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Book not found with id: " + id));
    }

    @Transactional
    public Book createBook(BookDto bookDto) {
        if (bookRepository.existsByIsbn(bookDto.getIsbn())) {
            throw new IllegalArgumentException("Book with ISBN " + bookDto.getIsbn() + " already exists");
        }

        Author author = authorRepository.findById(bookDto.getAuthorId())
                .orElseThrow(() -> new IllegalArgumentException("Author not found with id: " + bookDto.getAuthorId()));

        Book book = new Book();
        book.setTitle(bookDto.getTitle());
        book.setAuthor(author);
        book.setPublicationYear(bookDto.getPublicationYear());
        book.setIsbn(bookDto.getIsbn());
        book.setDescription(bookDto.getDescription());
        book.setGenre(bookDto.getGenre());
        book.setPageCount(bookDto.getPageCount());
        book.setPublisher(bookDto.getPublisher());
        book.setLanguage(bookDto.getLanguage());
        book.setPrice(bookDto.getPrice());

        Book savedBook = bookRepository.save(book);

        author.getBooks().add(savedBook);
        authorRepository.save(author);

        return savedBook;
    }

    public List<Book> searchBooks(String author, Integer year, String genre, String title) {
        if (author == null && year == null && genre == null && title == null) {
            return getAllBooks();
        }

        List<Book> results = new ArrayList<>();

        if (author != null && !author.trim().isEmpty()) {
            results.addAll(bookRepository.findByAuthorFirstNameContainingIgnoreCaseOrAuthorLastNameContainingIgnoreCase(
                    author, author));
        }

        if (year != null) {
            results.addAll(bookRepository.findByPublicationYear(year));
        }

        if (genre != null && !genre.trim().isEmpty()) {
            results.addAll(bookRepository.findByGenreContainingIgnoreCase(genre));
        }

        if (title != null && !title.trim().isEmpty()) {
            results.addAll(bookRepository.findByTitleContainingIgnoreCase(title));
        }

        Set<Book> uniqueResults = new LinkedHashSet<>(results);
        return new ArrayList<>(uniqueResults);
    }
}