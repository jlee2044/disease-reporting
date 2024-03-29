package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.DatabaseService;

public class DatabaseServiceTest {
    private DatabaseService databaseService;

    @BeforeEach
    public void setUp() {
        databaseService = new DatabaseService();
    }

    @Test
    public void testSaveNewUser() {
        databaseService.saveUser("user1", "user1@example.com", "password", 0);
        User user = databaseService.getUserByUsername("user1");
        assertNotNull(user);
        assertEquals("user1", user.getUsername());
        assertEquals("user1@example.com", user.getEmail());
        assertEquals(0, user.getPermission());
        assertEquals(1, user.getUserID());
    }

    @Test
    public void testUpdateExistingUser() {
        databaseService.saveUser("user2", "user2@example.com", "password", 0);
        databaseService.saveUser("user2", "user2@example.com", "newpassword", 1);
        User user = databaseService.getUserByUsername("user2");
        assertNotNull(user);
        assertEquals("user2@example.com", user.getEmail());
        assertEquals(1, user.getPermission());
    }

    @Test
    public void testGetNonExistingUser() {
        User user = databaseService.getUserByUsername("nonexistinguser");
        assertNull(user);
    }
}
