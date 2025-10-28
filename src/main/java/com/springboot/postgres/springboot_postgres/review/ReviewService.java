package com.springboot.postgres.springboot_postgres.review;

import java.util.List;

public interface ReviewService {
    List<Review> getAllReviews(Long companyId);
    Boolean addReview(Long companyId, Review review);
    Review getReviewById(Long companyId, Long reviewId);
    Boolean updateReview(Long companyId, Long reviewId, Review review);
    Boolean deleteReview(Long companyId, Long reviewId);
}
