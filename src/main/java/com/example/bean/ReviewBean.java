package com.example.bean;

import com.example.event.ReviewSubmitted;
import com.example.model.Employee;
import com.example.model.PerformanceReview;
import com.example.repo.ReviewRepository;

import javax.annotation.PostConstruct;
import javax.enterprise.context.RequestScoped;
import javax.enterprise.event.Event;
import javax.inject.Inject;
import javax.inject.Named;
import javax.faces.application.FacesMessage; // ✅ added
import javax.faces.context.FacesContext; // ✅ added
import java.io.Serializable;
import java.time.LocalDate;

@Named
@RequestScoped
public class ReviewBean implements Serializable {

    private PerformanceReview review;
    private Long employeeId;

    private ReviewRepository repo = new ReviewRepository();

    @Inject
    private Event<ReviewSubmitted> reviewEvent;

    @PostConstruct
    public void init() {
        review = new PerformanceReview();
        review.setReviewDate(LocalDate.now());
    }

    public String submit() {
        if (employeeId == null) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Please select an employee", null));
            return null;
        }

        Employee emp = repo.findEmployeeById(employeeId);
        review.setEmployee(emp);

        repo.save(review);
        reviewEvent.fire(new ReviewSubmitted(review));

        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Review submitted for " + emp.getFullName(), null));

        review = new PerformanceReview();
        review.setReviewDate(LocalDate.now());
        employeeId = null;

        return "dashboard.xhtml?faces-redirect=true";
    }

    // getters & setters
    public PerformanceReview getReview() {
        return review;
    }

    public void setReview(PerformanceReview review) {
        this.review = review;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }
}
