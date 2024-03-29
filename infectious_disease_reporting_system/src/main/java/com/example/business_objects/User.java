package com.example;

public abstract class User {
    protected int userID; // This will be set after insertion into the database in numerical order when the user was added
    protected String username;
    protected String email;
    protected String password;
    protected int permission;

    public User(String username, String email, String password, int permission) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.permission = permission;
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

    // Username might not typically be changed, but if it can be, you would include validation
    public void setUsername(String username) {
        // Include validation if there are constraints on the username
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Passwords should not be retrieved, so no getter for password

    public boolean checkPassword(String password) {
        // In real application, use encrypted/hashed comparison
        return this.password.equals(password);
    }

    public void updatePassword(String oldPassword, String newPassword) {
        // Include logic to validate old password and complexity of new password
        if (checkPassword(oldPassword)) {
            // Add complexity check for newPassword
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

    // This could be an abstract method if the permission checking logic is different for each user type
    public boolean hasPermission(int permission) {
        // Simple check: users have permissions levels, higher level means more permissions
        return this.permission == permission;
    }
}