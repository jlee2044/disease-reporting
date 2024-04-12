package com.example;

import java.util.HashMap;
import java.util.Map;

public class DatabaseService {
    private Map<String, User> users = new HashMap<>();
    private int lastUserId = 0; // Counter to keep track of the last used userID

    public User getUserByUsername(String username) {
        return users.get(username);
    }

    public void saveUser(String username, int anumber, String email, String password, int permission) {
        User user = users.get(username);
        if (user == null) {
            // This is a new user
            lastUserId++;
            if (permission == 0) {
                user = new ImmigrantUser(username, anumber, email, password, permission);
            } else if (permission == 1) {
                user = new USCISOfficial(username, anumber, email, password, permission);
            }
            user.setUserID(lastUserId);
            users.put(username, user);
        } else {
            // Update existing user's details
            user.setEmail(email);
            user.setPermission(permission);
        }
    }
}
