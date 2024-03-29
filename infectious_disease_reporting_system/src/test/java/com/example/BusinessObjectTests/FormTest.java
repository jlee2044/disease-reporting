package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.Document;
import com.example.Form;

public class FormTest {

    @Test
    public void testFormCreation() {
        Form form = new Form(1, "Denge Fever");
        assertEquals(1, form.getUserID());
        assertEquals("Denge Fever", form.getDiseaseName());
        assertEquals("Pending", form.getStatus());
        assertTrue(form.getDocuments().isEmpty());
    }

    @Test
    public void testSetFormID() {
        Form form = new Form(1, "COVID-19");
        form.setFormID(10);
        assertEquals(10, form.getFormID());
    }

    @Test
    public void testSetUserID() {
        Form form = new Form(1, "Yellow Fever");
        form.setUserID(2);
        assertEquals(2, form.getUserID());
    }

    @Test
    public void testSetDiseaseName() {
        Form form = new Form(1, "COVID-19");
        form.setDiseaseName("Flu");
        assertEquals("Flu", form.getDiseaseName());
    }

    @Test
    public void testSetStatus() {
        Form form = new Form(1, "COVID-19");
        form.setStatus("Reviewed");
        assertEquals("Reviewed", form.getStatus());
    }

    @Test
    public void testAddDocument() {
        Form form = new Form(1, "COVID-19");
        Document document = new Document("TestDocument", "PDF", new byte[]{1, 2, 3});
        form.addDocument(document);
        assertEquals(1, form.getDocuments().size());
        assertEquals(document, form.getDocuments().get(0));
    }
}
