package com.example;

import java.util.ArrayList;
import java.util.List;

public class Form {
    private int formID;
    private int userID; // ID of the user who submitted the form
    private String diseaseName;
    private String status; // e.g., "Pending", "Reviewed", "Approved"
    private List<Document> documents; // List of documents associated with the form

    public Form(int userID, String diseaseName) {
        this.userID = userID;
        this.diseaseName = diseaseName;
        this.status = "Pending"; // Default status
        this.documents = new ArrayList<>();
    }

    // Getters and setters
    public int getFormID() {
        return formID;
    }

    public void setFormID(int formID) {
        this.formID = formID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getDiseaseName() {
        return diseaseName;
    }

    public void setDiseaseName(String diseaseName) {
        this.diseaseName = diseaseName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<Document> getDocuments() {
        return documents;
    }

    public void setDocuments(List<Document> documents) {
        this.documents = documents;
    }

    public void addDocument(Document document) {
        this.documents.add(document);
    }
}
