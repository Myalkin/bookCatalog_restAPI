package com.example.bookcatalog.repository;

import com.example.bookcatalog.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByBookId(Long bookId);

    List<Review> findByRatingGreaterThanEqual(Integer minRating);

    List<Review> findByBookIdAndRating(Long bookId, Integer rating);
}