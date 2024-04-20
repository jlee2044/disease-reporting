package com.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.LocalDateTime;

public class DatabaseService {
    private static DatabaseService instance;
    private Map<Integer, User> users = new HashMap<>();
    private Map<Integer, List<Form>> formsByUserId = new HashMap<>();
    private Map<Integer, Form> formsById = new HashMap<>();
    private Map<Integer, List<Notification>> notificationsByUserId = new HashMap<>();
    
    private int lastUserId = 0;   //To track the last user ID assigned
    private int lastFormId = 0;   //To track the last form ID assigned

    private DatabaseService() {}

    public static synchronized DatabaseService getInstance() {
        if (instance == null) {
            instance = new DatabaseService();
        }
        return instance;
    }

    public User getUserByUsername(String username) {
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
        System.out.println("Saving form for user ID: " + form.getUserID());
        if (form.getFormID() <= 0) {
            form.setFormID(++lastFormId);
        }
        formsById.put(form.getFormID(), form); 
        List<Form> userForms = formsByUserId.computeIfAbsent(form.getUserID(), k -> new ArrayList<>());

        int index = -1;
        for (int i = 0; i < userForms.size(); i++) {
            if (userForms.get(i).getFormID() == form.getFormID()) {
                index = i;
                break;
            }
        }
        if (index != -1) {
            userForms.set(index, form); 
        } else {
            userForms.add(form); 
        }
    }
    

    public void deleteForm(Form form) {
        List<Form> userForms = formsByUserId.get(form.getUserID());
        if (userForms != null) {
            userForms.remove(form);
            formsById.remove(form.getFormID());  
        }
    }

    public List<Form> getAllForms() {
        return new ArrayList<>(formsById.values());  
    }

    public void addNotification(int userId, Notification notification) {
        notificationsByUserId.computeIfAbsent(userId, k -> new ArrayList<>()).add(notification);
    }

    public List<Notification> getNotificationsByUserId(int userId) {
        return notificationsByUserId.getOrDefault(userId, new ArrayList<>());
    }

    public Form getFormById(int formId) {
        return formsById.get(formId);
    }

    public User getUserById(int userId) {
        return users.get(userId);
    }
}
