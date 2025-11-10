package com.example.bean;

import com.example.model.PerformanceReview;
import com.example.repo.ReviewRepository;

import javax.enterprise.context.RequestScoped;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@RequestScoped
public class ReviewsBean implements Serializable {
    private ReviewRepository repo = new ReviewRepository();

    public List<PerformanceReview> getReviews() {
        return repo.findAll();
    }
}
