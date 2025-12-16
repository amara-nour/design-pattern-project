package com.smartbooking.infrastructure.notification;

import com.smartbooking.domain.interfaces.NotificationChannel;

public class EmailNotification implements NotificationChannel {

    @Override
    public void notifyUser(String message) {
        System.out.println("Email envoyé : " + message);
    }
}
