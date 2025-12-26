package com.example.bookcatalog.service;

import com.example.bookcatalog.dto.AuthorDto;
import com.example.bookcatalog.entity.Author;
import com.example.bookcatalog.exception.AuthorNotFoundException;
import com.example.bookcatalog.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository authorRepository;

    public List<Author> getAllAuthors() {
        return authorRepository.findAll();
    }

    public Author getAuthorById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new AuthorNotFoundException("Author not found with id: " + id));
    }

    public Author createAuthor(AuthorDto authorDto) {
        Author author = new Author();
        author.setFirstName(authorDto.getFirstName());
        author.setLastName(authorDto.getLastName());
        author.setEmail(authorDto.getEmail());
        author.setBiography(authorDto.getBiography());

        return authorRepository.save(author);
    }

    public Author updateAuthor(Long id, AuthorDto authorDto) {
        Author existingAuthor = getAuthorById(id);

        existingAuthor.setFirstName(authorDto.getFirstName());
        existingAuthor.setLastName(authorDto.getLastName());
        existingAuthor.setEmail(authorDto.getEmail());
        existingAuthor.setBiography(authorDto.getBiography());

        return authorRepository.save(existingAuthor);
    }

    public void deleteAuthor(Long id) {
        if (!authorRepository.existsById(id)) {
            throw new AuthorNotFoundException("Author not found with id: " + id);
        }
        authorRepository.deleteById(id);
    }
}