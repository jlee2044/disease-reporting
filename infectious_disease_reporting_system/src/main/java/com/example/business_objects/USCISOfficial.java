package com.example;

import java.time.LocalDateTime;


public class USCISOfficial extends User {
    public USCISOfficial(String firstName, String lastName, String username, int anumber, String email, String password, int permission) {
        super(firstName, lastName, username, anumber, email, password, permission);
    }

    public void reviewForm(Form form) {
        form.setStatus("Reviewed");
    }

    public void authorizeForm(Form form) {
        form.setStatus("Approved");
    }

    public void sendNotification(ImmigrantUser user, String message) {
        LocalDateTime now = LocalDateTime.now();
        Notification notification = new Notification(user.getUserID(), message, now);
        
        user.receiveUpdate(notification);
    }

}
