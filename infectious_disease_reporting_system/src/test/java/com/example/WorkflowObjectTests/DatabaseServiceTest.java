package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.DatabaseService;

//test class for the databese
public class DatabaseServiceTest {
    private DatabaseService databaseService;

    @BeforeEach
    public void setUp() {
        databaseService = new DatabaseService();
    }

    //testing saving a new user into the databse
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

    //testing updating the user that already exists in the databse
    @Test
    public void testUpdateExistingUser() {
        databaseService.saveUser("user2", "user2@example.com", "password", 0);
        databaseService.saveUser("user2", "user2@example.com", "newpassword", 1);
        User user = databaseService.getUserByUsername("user2");
        assertNotNull(user);
        assertEquals("user2@example.com", user.getEmail());
        assertEquals(1, user.getPermission());
    }

    //testing to see if a user is in the system but they are not
    @Test
    public void testGetNonExistingUser() {
        User user = databaseService.getUserByUsername("nonexistinguser");
        assertNull(user);
    }
}
