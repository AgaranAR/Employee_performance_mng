package com.example.service;

import com.example.event.ReviewSubmitted;

import javax.enterprise.context.SessionScoped;
import javax.enterprise.event.Observes;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import java.io.Serializable;
import java.util.LinkedList;
import java.util.List;

@SessionScoped
public class NotificationService implements Serializable {

    private final List<String> notifications = new LinkedList<>();

    public void onReviewSubmitted(@Observes ReviewSubmitted evt) {
        String msg = "Review added for " + evt.getReview().getEmployee().getFullName();
        notifications.add(0, msg); // newest first

        // Add FacesMessage so layout's <h:messages> contains this text
        FacesContext faces = FacesContext.getCurrentInstance();
        if (faces != null) {
            faces.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, msg, null));
        }
    }

    public List<String> getNotifications() {
        return notifications;
    }
}
