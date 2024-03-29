package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.Document;

public class DocumentTest {

    @Test
    public void testDocumentCreation() {
        byte[] content = { 1, 2, 3, 4, 5 };
        Document document = new Document("Document", "PDF", content);
        assertEquals("Document", document.getName());
        assertEquals("PDF", document.getType());
        assertArrayEquals(content, document.getContent());
    }

    @Test
    public void testSetDocumentID() {
        Document document = new Document("TestDocument", "PDF", new byte[]{ 1, 2, 3, 4, 5 });
        document.setDocumentID(10);
        assertEquals(10, document.getDocumentID());
    }

    @Test
    public void testSetName() {
        Document document = new Document("TestDocument", "PDF", new byte[]{ 1, 2, 3, 4, 5 });
        document.setName("NewName");
        assertEquals("NewName", document.getName());
    }

    @Test
    public void testSetType() {
        Document document = new Document("TestDocument", "PDF", new byte[]{ 1, 2, 3, 4, 5 });
        document.setType("Image");
        assertEquals("Image", document.getType());
    }

    @Test
    public void testSetContent() {
        Document document = new Document("TestDocument", "PDF", new byte[]{ 1, 2, 3, 4, 5 });
        byte[] newContent = { 6, 7, 8, 9, 10 };
        document.setContent(newContent);
        assertArrayEquals(newContent, document.getContent());
    }
}
