package com.example;

import com.example.User;
import com.example.ImmigrantUser;
import com.example.USCISOfficial;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

//class for testing the User class, USCIS official class, 
public class UserTest {

    @Test
    public void testUserCreation() {
        User user = new ImmigrantUser("testuser", "test@example.com", "password123", 1);
        assertEquals("testuser", user.getUsername());
        assertEquals("test@example.com", user.getEmail());
        assertTrue(user.checkPassword("password123"));
        assertEquals(1, user.getPermission());
    }

    //testing the method to update the password
    @Test
    public void testPasswordUpdate() {
        User user = new ImmigrantUser("testuser", "test@example.com", "password123", 1);
        user.updatePassword("password123", "newpassword");
        assertTrue(user.checkPassword("newpassword"));
    }

    //testing the method to check use permissions of the user (0 = false, 1 =true)
    @Test
    public void testPermission() {
        User user = new USCISOfficial("testuser", "test@example.com", "password123", 1);
        assertTrue(user.hasPermission(1));
        assertFalse(user.hasPermission(0));
    }

    //testing setting the iser ID
    @Test
    public void testSetUserID() {
        User user = new ImmigrantUser("testuser", "test@example.com", "password123", 1);
        user.setUserID(10);
        assertEquals(10, user.getUserID());
    }

    //testing setting the username
    @Test
    public void testSetUsername() {
        User user = new ImmigrantUser("testuser", "test@example.com", "password123", 1);
        user.setUsername("newusername");
        assertEquals("newusername", user.getUsername());
    }

    //testing setting the eamil
    @Test
    public void testSetEmail() {
        User user = new ImmigrantUser("testuser", "test@example.com", "password123", 1);
        user.setEmail("newemail@example.com");
        assertEquals("newemail@example.com", user.getEmail());
    }

    //testing reseting the iser permission to Immigrant User
    @Test
    public void testSetPermission() {
        User user = new ImmigrantUser("testuser", "test@example.com", "password123", 1);
        user.setPermission(0);
        assertEquals(0, user.getPermission());
    }
}
