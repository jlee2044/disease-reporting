package com.example;

import java.util.HashMap;
import java.util.Map;

public class DatabaseService {
    private static DatabaseService instance;
    private Map<String, User> users = new HashMap<>();
    private int lastUserId = 0;

    // Private constructor prevents instantiation from other classes
    private DatabaseService() {}

    // Global access point to the instance
    public static synchronized DatabaseService getInstance() {
        if (instance == null) {
            instance = new DatabaseService();
        }
        return instance;
    }

    public User getUserByUsername(String username) {
        return users.get(username);
    }

    public void saveUser(String firstName, String lastName, String username, int anumber, String email, String password, int permission) {
        User user = users.get(username);
        if (user == null) {
            // This is a new user
            lastUserId++;
            if (permission == 0) {
                user = new ImmigrantUser(firstName, lastName, username, anumber, email, password, permission);
            } else if (permission == 1) {
                user = new USCISOfficial(firstName, lastName, username, anumber, email, password, permission);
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
