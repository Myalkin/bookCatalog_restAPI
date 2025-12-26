package com.example.bookcatalog.controller;

import com.example.bookcatalog.dto.ReviewDto;
import com.example.bookcatalog.entity.Review;
import com.example.bookcatalog.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books/{bookId}/reviews")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ReviewController {

    private final ReviewService reviewService;

    @GetMapping
    public ResponseEntity<List<Review>> getReviewsByBookId(@PathVariable Long bookId) {
        List<Review> reviews = reviewService.getReviewsByBookId(bookId);
        return ResponseEntity.ok(reviews);
    }

    @PostMapping
    public ResponseEntity<Review> createReview(@PathVariable Long bookId,
                                               @Valid @RequestBody ReviewDto reviewDto) {
        Review createdReview = reviewService.createReview(bookId, reviewDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdReview);
    }
}