package com.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DatabaseService {
    private static DatabaseService instance;
    private Map<Integer, User> users = new HashMap<>();
    private Map<Integer, List<Form>> formsByUserId = new HashMap<>();
    private int lastUserId = 0;

    private DatabaseService() {}

    public static synchronized DatabaseService getInstance() {
        if (instance == null) {
            instance = new DatabaseService();
        }
        return instance;
    }

    public User getUserByUsername(String username) {
        // Assume User class has a getUsername() method
        return users.values().stream()
                .filter(u -> username.equals(u.getUsername()))
                .findFirst()
                .orElse(null);
    }

    public void saveUser(User user) {
        if (!users.containsKey(user.getUserID())) {
            user.setUserID(++lastUserId);
        }
        users.put(user.getUserID(), user);
    }

    public List<Form> getFormsByUserId(int userId) {
        return formsByUserId.getOrDefault(userId, new ArrayList<>());
    }

    public void saveForm(Form form) {
        formsByUserId.computeIfAbsent(form.getUserID(), k -> new ArrayList<>()).add(form);
    }

    public void deleteForm(Form form) {
        List<Form> userForms = formsByUserId.get(form.getUserID());
        if (userForms != null) {
            userForms.remove(form);
        }
    }

    public List<Form> getAllForms() {
        List<Form> allForms = new ArrayList<>();
        for (User user : users.values()) {
            if (user instanceof ImmigrantUser) {
                allForms.addAll(((ImmigrantUser) user).getForms());
            }
        }
        return allForms;
    }
    
}
