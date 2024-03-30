package com.example;

import com.example.User;
import com.example.ImmigrantUser;
import com.example.USCISOfficial;
import com.example.Form;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

//class for testing the workflow of the USCIS official
public class USCISOfficialWorkflowTest {

    //test to change the form to reviewed
    @Test
    public void testUSCISOfficialReviewForm() {
        USCISOfficial official = new USCISOfficial("official", "official@example.com", "password123", 1);
        Form form = new Form(1, "COVID-19");
        official.reviewForm(form);
        assertEquals("Reviewed", form.getStatus());
    }

    //test to approve the form
    @Test
    public void testUSCISOfficialAuthorizeForm() {
        USCISOfficial official = new USCISOfficial("official", "official@example.com", "password123", 1);
        Form form = new Form(1, "COVID-19");
        official.authorizeForm(form);
        assertEquals("Approved", form.getStatus());
    }

    //test to make the form pending review
    @Test
    public void testUSCISOfficialReviewFormFail() {
        USCISOfficial official = new USCISOfficial("official", "official@example.com", "password123", 1);
        Form form = new Form(1, "COVID-19");
        official.reviewForm(form);
        assertEquals("Pending", form.getStatus());
    }

    //test to see if the form has been reviewed which will fail
    @Test
    public void testUSCISOfficialAuthorizeFormFail() {
        USCISOfficial official = new USCISOfficial("official", "official@example.com", "password123", 1);
        Form form = new Form(1, "COVID-19");
        official.authorizeForm(form);
        assertEquals("Reviewed", form.getStatus());
    }

    //test to sent a notification to a user that fails for now
    @Test
    public void testUSCISOfficialSendNotificationFail() {
        USCISOfficial official = new USCISOfficial("official", "official@example.com", "password123", 1);
        ImmigrantUser user = new ImmigrantUser("user", "user@example.com", "password123", 0);
        official.sendNotification(user, "Your form has been reviewed.");
    }
}