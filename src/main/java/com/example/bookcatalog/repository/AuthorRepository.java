package com.example.bookcatalog.repository;

import com.example.bookcatalog.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    Optional<Author> findByEmail(String email);

    boolean existsByEmail(String email);

    List<Author> findByFirstNameContainingIgnoreCase(String firstName);

    List<Author> findByLastNameContainingIgnoreCase(String lastName);

    List<Author> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
            String firstName, String lastName);

    @Query("SELECT a FROM Author a WHERE " +
            "LOWER(CONCAT(a.firstName, ' ', a.lastName)) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Author> searchByName(@Param("name") String name);

    @Query("SELECT a, COUNT(b) as bookCount FROM Author a " +
            "LEFT JOIN Book b ON b.author.id = a.id " +
            "GROUP BY a.id " +
            "ORDER BY bookCount DESC")
    List<Object[]> findAuthorsWithBookCount();

    @Query("SELECT a, SIZE(a.books) as bookCount FROM Author a " +
            "ORDER BY bookCount DESC")
    List<Object[]> findAuthorsWithBookCountAlternative();

    @Query("SELECT a FROM Author a WHERE SIZE(a.books) = 0")
    List<Author> findAuthorsWithoutBooks();

    @Query("SELECT DISTINCT b.author FROM Book b WHERE LOWER(b.genre) LIKE LOWER(CONCAT('%', :genre, '%'))")
    List<Author> findAuthorsByBookGenre(@Param("genre") String genre);

    List<Author> findAllByOrderByLastNameAsc();
}