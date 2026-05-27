package com.hotel.reviewservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long hotelId;
    private Long customerId;
    private String comment;
    private double rating; // 1 to 5

    public Review() {}

    public Review(Long id, Long hotelId, Long customerId, String comment, double rating) {
        this.id = id;
        this.hotelId = hotelId;
        this.customerId = customerId;
        this.comment = comment;
        this.rating = rating;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getHotelId() { return hotelId; }
    public void setHotelId(Long hotelId) { this.hotelId = hotelId; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }
}
