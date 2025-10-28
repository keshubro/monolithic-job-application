package com.springboot.postgres.springboot_postgres.review;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies/{companyId}")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/reviews")
    public ResponseEntity<List<Review>> getAllReviews(@PathVariable Long companyId) {
        List<Review> reviews = reviewService.getAllReviews(companyId);
        return new ResponseEntity<>(reviews, HttpStatus.OK);
    }

    @GetMapping("/reviews/{reviewId}")
    public ResponseEntity<Review> getReviewById(@PathVariable Long companyId, @PathVariable Long reviewId) {
        Review review = reviewService.getReviewById(companyId, reviewId);

        if(review != null) {
            return new ResponseEntity<>(review, HttpStatus.OK);
        }

        return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
    }

    @PostMapping("/reviews")
    public ResponseEntity<String> addReview(@PathVariable Long companyId, @RequestBody Review review) {
        Boolean isAdded = reviewService.addReview(companyId, review);

        if(isAdded) {
            return new ResponseEntity<>("Review successfully added", HttpStatus.OK);
        }

        return new ResponseEntity<>("Review could not be added", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @PutMapping("/reviews/{reviewId}")
    public ResponseEntity<String> updateReview(@PathVariable Long companyId, @PathVariable Long reviewId, @RequestBody Review review) {
        boolean isUpdated = reviewService.updateReview(companyId, reviewId, review);

        if(isUpdated) {
            return new ResponseEntity<>("Review successfully updated", HttpStatus.OK);
        }

        return new ResponseEntity<>("Review could not be updated", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @DeleteMapping("/reviews/{reviewId}")
    public ResponseEntity<String> deleteReview(@PathVariable Long companyId, @PathVariable Long reviewId) {
        boolean isDeleted = reviewService.deleteReview(companyId, reviewId);

        if(isDeleted) {
            return new ResponseEntity<>("Review successfully deleted", HttpStatus.OK);
        }

        return new ResponseEntity<>("Review could not be deleted", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
