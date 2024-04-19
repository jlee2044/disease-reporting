package com.example;

public abstract class User {
    protected String firstName;
    protected String lastName;
    protected int userID; // This will be set after insertion into the database in numerical order when the user was added
    protected String username;
    protected int anumber;
    protected String email;
    protected String password;
    protected int permission;

    public User(String firstName, String lastName, String username, int anumber, String email, String password, int permission) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.username = username;
        this.anumber = anumber;
        this.email = email;
        this.password = password;
        this.permission = permission;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName; 
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName; 
    }
    
    public int getUserID() {
        return userID;
    }

    // Set the userID after insertion into the database
    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public int getanumber() {
        return anumber;
    }

    public void seanumber(int anumber) {
        this.anumber = anumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    //passwords should not be retrieved, so no getter for password

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }

    public void updatePassword(String oldPassword, String newPassword) {
        if (checkPassword(oldPassword)) {
            this.password = newPassword;
        } else {
            // Throw an exception or handle the error state
        }
    }

    public int getPermission() {
        return permission;
    }

    public void setPermission(int permission) {
        this.permission = permission;
    }

    public boolean hasPermission(int permission) {
        //users have permissions levels, higher level means more permissions
        return this.permission == permission;
    }
}