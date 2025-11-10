package com.example.bean;

import com.example.service.NotificationService;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@RequestScoped
public class NotificationBean implements Serializable {

    @Inject
    private NotificationService notificationService;

    public List<String> getNotifications() {
        return notificationService.getNotifications();
    }
}
