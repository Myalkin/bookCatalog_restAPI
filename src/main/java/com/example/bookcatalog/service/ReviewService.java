package com.example.bookcatalog.service;

import com.example.bookcatalog.dto.ReviewDto;
import com.example.bookcatalog.entity.Book;
import com.example.bookcatalog.entity.Review;
import com.example.bookcatalog.exception.BookNotFoundException;
import com.example.bookcatalog.repository.BookRepository;
import com.example.bookcatalog.repository.ReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final BookRepository bookRepository;

    public List<Review> getReviewsByBookId(Long bookId) {
        return reviewRepository.findByBookId(bookId);
    }

    public Review createReview(Long bookId, ReviewDto reviewDto) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new BookNotFoundException("Book not found with id: " + bookId));

        Review review = new Review();
        review.setBook(book);
        review.setReviewerName(reviewDto.getReviewerName());
        review.setContent(reviewDto.getContent());
        review.setRating(reviewDto.getRating());

        return reviewRepository.save(review);
    }
}