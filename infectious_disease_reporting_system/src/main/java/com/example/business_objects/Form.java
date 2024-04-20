package com.example;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;

public class Form {
    private int formID;
    private int userID; // ID of the user who submitted the form
    private String fullName;
    private String dob;
    private String nationality;
    private String diseaseName;
    private String status; // e.g., "Pending", "Reviewed", "Approved"
    private List<Document> documents; // List of documents associated with the form
    private LocalDateTime dateSubmitted;
    private static int lastFormID = 0;

    public Form(String fullName, String dob, String nationality, int userID, String diseaseName) {
        this.userID = userID;
        this.fullName = fullName;
        this.dob = dob;
        this.nationality = nationality;
        this.diseaseName = diseaseName;
        this.status = "Pending"; // Default status
        this.documents = new ArrayList<>();
        this.dateSubmitted = LocalDateTime.now();
        this.formID = ++lastFormID;
    }

    // Getters and setters
    public int getFormID() {
        return formID;
    }

    public void setFormID(int formID) {
        this.formID = formID;
    }

    public static void resetFormIDCounter() {
        lastFormID = 0;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getDOB() {
        return dob;
    }

    public void setDOB(String dob) {
        this.dob = dob;
    }

    public String getNationality() {
        return nationality;
    }

    public void setNationality(String nationality) {
        this.nationality = nationality;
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

    public LocalDateTime getDateSubmitted() {
        return dateSubmitted;
    }

    public void setDateSubmitted(LocalDateTime dateSubmitted) {
        this.dateSubmitted = dateSubmitted;
    }
}
