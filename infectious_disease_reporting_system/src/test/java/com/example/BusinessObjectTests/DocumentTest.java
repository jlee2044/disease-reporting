package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import com.example.Document;

//test class for the document class
public class DocumentTest {

    //testing document creation
    @Test
    public void testDocumentCreation() {
        byte[] content = { 1, 2, 3, 4, 5 };
        Document document = new Document("Document", "PDF", content);
        assertEquals("Document", document.getName());
        assertEquals("PDF", document.getType());
        assertArrayEquals(content, document.getContent());
    }

    //testing setting and updating the document ID
    @Test
    public void testSetDocumentID() {
        Document document = new Document("TestDocument", "PDF", new byte[]{ 1, 2, 3, 4, 5 });
        document.setDocumentID(10);
        assertEquals(10, document.getDocumentID());
    }

    //testing the setting and updating of the document name
    @Test
    public void testSetName() {
        Document document = new Document("TestDocument", "PDF", new byte[]{ 1, 2, 3, 4, 5 });
        document.setName("NewName");
        assertEquals("NewName", document.getName());
    }

    //testing the typre of the document
    @Test
    public void testSetType() {
        Document document = new Document("TestDocument", "PDF", new byte[]{ 1, 2, 3, 4, 5 });
        document.setType("Image");
        assertEquals("Image", document.getType());
    }

    //will be different in the future for the content of the document once it gets implemented fully
    //testing setting the contents of the document
    @Test
    public void testSetContent() {
        Document document = new Document("TestDocument", "PDF", new byte[]{ 1, 2, 3, 4, 5 });
        byte[] newContent = { 6, 7, 8, 9, 10 };
        document.setContent(newContent);
        assertArrayEquals(newContent, document.getContent());
    }
}
