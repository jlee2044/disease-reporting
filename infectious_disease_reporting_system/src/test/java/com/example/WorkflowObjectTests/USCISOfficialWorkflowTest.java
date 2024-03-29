package com.example;

import com.example.User;
import com.example.ImmigrantUser;
import com.example.USCISOfficial;
import com.example.Form;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class USCISOfficialWorkflowTest {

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

    @Test
    public void testUSCISOfficialReviewFormFail() {
        USCISOfficial official = new USCISOfficial("official", "official@example.com", "password123", 1);
        Form form = new Form(1, "COVID-19");
        official.reviewForm(form);
        // This test is expected to fail because the form status is intentionally set incorrectly
        assertEquals("Pending", form.getStatus());
    }

    @Test
    public void testUSCISOfficialAuthorizeFormFail() {
        USCISOfficial official = new USCISOfficial("official", "official@example.com", "password123", 1);
        Form form = new Form(1, "COVID-19");
        official.authorizeForm(form);
        // This test is expected to fail because the form status is intentionally set incorrectly
        assertEquals("Reviewed", form.getStatus());
    }

    @Test
    public void testUSCISOfficialSendNotificationFail() {
        USCISOfficial official = new USCISOfficial("official", "official@example.com", "password123", 1);
        ImmigrantUser user = new ImmigrantUser("user", "user@example.com", "password123", 0);
        official.sendNotification(user, "Your form has been reviewed.");
    }
}