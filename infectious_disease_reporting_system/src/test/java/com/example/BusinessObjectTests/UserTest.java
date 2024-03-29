package com.example;

import com.example.User;
import com.example.ImmigrantUser;
import com.example.USCISOfficial;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserTest {

    @Test
    public void testUserCreation() {
        User user = new ImmigrantUser("testuser", "test@example.com", "password123", 1);
        assertEquals("testuser", user.getUsername());
        assertEquals("test@example.com", user.getEmail());
        assertTrue(user.checkPassword("password123"));
        assertEquals(1, user.getPermission());
    }

    @Test
    public void testPasswordUpdate() {
        User user = new ImmigrantUser("testuser", "test@example.com", "password123", 1);
        user.updatePassword("password123", "newpassword");
        assertTrue(user.checkPassword("newpassword"));
    }

    @Test
    public void testPermission() {
        User user = new USCISOfficial("testuser", "test@example.com", "password123", 1);
        assertTrue(user.hasPermission(1));
        assertFalse(user.hasPermission(2));
    }

    @Test
    public void testSetUserID() {
        User user = new ImmigrantUser("testuser", "test@example.com", "password123", 1);
        user.setUserID(10);
        assertEquals(10, user.getUserID());
    }

    @Test
    public void testSetUsername() {
        User user = new ImmigrantUser("testuser", "test@example.com", "password123", 1);
        user.setUsername("newusername");
        assertEquals("newusername", user.getUsername());
    }

    @Test
    public void testSetEmail() {
        User user = new ImmigrantUser("testuser", "test@example.com", "password123", 1);
        user.setEmail("newemail@example.com");
        assertEquals("newemail@example.com", user.getEmail());
    }

    @Test
    public void testSetPermission() {
        User user = new ImmigrantUser("testuser", "test@example.com", "password123", 1);
        user.setPermission(2);
        assertEquals(2, user.getPermission());
    }

    @Test
    public void testUSCISOfficialReviewForm() {
        USCISOfficial official = new USCISOfficial("official", "official@example.com", "password123", 1);
        Form form = new Form(1, "COVID-19");
        official.reviewForm(form);
        assertEquals("Reviewed", form.getStatus());
    }

    @Test
    public void testUSCISOfficialAuthorizeForm() {
        USCISOfficial official = new USCISOfficial("official", "official@example.com", "password123", 1);
        Form form = new Form(1, "COVID-19");
        official.authorizeForm(form);
        assertEquals("Approved", form.getStatus());
    }
}
