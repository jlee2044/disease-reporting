package com.example;

import java.util.ArrayList;
import java.util.List;

public class ImmigrantUser extends User {
    private List<Form> forms;

    public ImmigrantUser(String firstName, String lastName, String username, int anumber, String email, String password, int permission) {
        super(firstName, lastName, username, anumber, email, password, permission);
        this.forms = new ArrayList<>();
    }

    public void reportDisease(Form form) {
        forms.add(form);
    }

    // Method to receive updates on form status
    public void receiveUpdate(String updateMessage) {
    }

    // Getters and setters for the forms list
    public List<Form> getForms() {
        return forms;
    }

    public void setForms(List<Form> forms) {
        this.forms = forms;
    }
}
