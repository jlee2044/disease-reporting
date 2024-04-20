package com.example;

import java.time.LocalDateTime;

public class Notification {
    private int userId;
    private String message;
    private LocalDateTime date;

    public Notification(int userId, String message, LocalDateTime date) {
        this.userId = userId;
        this.message = message;
        this.date = date;
    }

    public int getUserId() {
        return userId;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getDate() {
        return date;
    }
}
