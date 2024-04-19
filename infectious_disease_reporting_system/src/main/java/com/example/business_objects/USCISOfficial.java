package com.example;

public class USCISOfficial extends User {
    public USCISOfficial(String firstName, String lastName, String username, int anumber, String email, String password, int permission) {
        super(firstName, lastName, username, anumber, email, password, permission);
    }

    public void reviewForm(Form form) {
        //setting the form status to "Reviewed"
        form.setStatus("Reviewed");
    }

    public void authorizeForm(Form form) {
        //setting the form status to "Approved"
        form.setStatus("Approved");
    }

    public void sendNotification(ImmigrantUser user, String message) {
        //updating the user's notification list, sending an email, etc.
        //will be implemented later
        user.receiveUpdate(message);
    }

}
