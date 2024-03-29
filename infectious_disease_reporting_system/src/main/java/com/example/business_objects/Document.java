package com.example;

public class Document {
    private int documentID;
    private String name;
    private String type; // e.g., "PDF", "Image", "Text"
    private byte[] content; // The actual content of the document, typically stored as a byte array

    public Document(String name, String type, byte[] content) {
        this.name = name;
        this.type = type;
        this.content = content;
    }

    // Getters and setters
    public int getDocumentID() {
        return documentID;
    }

    public void setDocumentID(int documentID) {
        this.documentID = documentID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public byte[] getContent() {
        return content;
    }

    public void setContent(byte[] content) {
        this.content = content;
    }
}
