package com.example.event;

import com.example.model.PerformanceReview;

public class ReviewSubmitted {
    private final PerformanceReview review;

    public ReviewSubmitted(PerformanceReview review) {
        this.review = review;
    }

    public PerformanceReview getReview() {
        return review;
    }
}
