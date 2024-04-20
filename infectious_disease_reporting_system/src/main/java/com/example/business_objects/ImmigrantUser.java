package com.example;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class ImmigrantUser extends User {
    private List<Form> forms;
    private List<Notification> notifications;

    public ImmigrantUser(String firstName, String lastName, String username, int anumber, String email, String password, int permission) {
        super(firstName, lastName, username, anumber, email, password, permission);
        this.forms = new ArrayList<>();
        this.notifications = new ArrayList<>();
    }

    public void reportDisease(Form form) {
        forms.add(form);
    }

    public void receiveUpdate(Notification notification) {
        notifications.add(notification);
    }

    public List<Form> getForms() {
        return forms;
    }

    public void setForms(List<Form> forms) {
        this.forms = forms;
    }

    public List<Notification> getNotifications() {
        return notifications;
    }
}
