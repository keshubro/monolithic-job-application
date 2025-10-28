package com.springboot.postgres.springboot_postgres.review.impl;

import com.springboot.postgres.springboot_postgres.company.Company;
import com.springboot.postgres.springboot_postgres.company.CompanyService;
import com.springboot.postgres.springboot_postgres.review.Review;
import com.springboot.postgres.springboot_postgres.review.ReviewRepository;
import com.springboot.postgres.springboot_postgres.review.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;
    @Autowired
    private CompanyService companyService;

    @Override
    public List<Review> getAllReviews(Long companyId) {
        List<Review> reviews = reviewRepository.findByCompanyId(companyId);
        return reviews;
    }

    @Override
    public Boolean addReview(Long companyId, Review review) {
        Company company = companyService.getCompanyById(companyId);

        if(company != null) {
            review.setCompany(company);
            reviewRepository.save(review);
            return true;
        }

        return false;
    }

    @Override
    public Review getReviewById(Long companyId, Long reviewId) {
        List<Review> allReviews = getAllReviews(companyId);
        return allReviews.stream().filter(review -> review.getId().equals(reviewId)).findFirst().orElse(null);
    }

    @Override
    public Boolean updateReview(Long companyId, Long reviewId, Review review) {
        Company company = companyService.getCompanyById(companyId);
        Review existingReview = getReviewById(companyId, reviewId);

        if(existingReview != null) {
            existingReview.setCompany(company);
            existingReview.setRating(review.getRating());
            existingReview.setTitle(review.getTitle());
            existingReview.setDescription(review.getDescription());

            reviewRepository.save(existingReview);

            return true;
        }

        return false;
    }

    @Override
    public Boolean deleteReview(Long companyId, Long reviewId) {
        Company company = companyService.getCompanyById(companyId);
        Review review = reviewRepository.findById(reviewId).orElse(null);

        if(company != null && review != null) {
            company.getReviews().remove(review);
            companyService.updateCompany(company, companyId);
            reviewRepository.deleteById(reviewId);

            return true;
        }

        return false;
    }
}
