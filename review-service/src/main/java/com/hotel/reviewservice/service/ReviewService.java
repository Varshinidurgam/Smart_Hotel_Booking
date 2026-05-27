package com.hotel.reviewservice.service;

import com.hotel.reviewservice.entity.Review;
import com.hotel.reviewservice.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository repository;

    public Review addReview(Review review) {
        return repository.save(review);
    }

    public List<Review> getReviewsByHotel(Long hotelId) {
        return repository.findByHotelId(hotelId);
    }
}
