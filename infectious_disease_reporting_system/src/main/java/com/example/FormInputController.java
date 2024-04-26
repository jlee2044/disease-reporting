package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.TextArea;
import javafx.scene.control.Label;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;

public class FormInputController {

    @FXML
    private TextField fullNameField;
    @FXML
    private TextField dateOfBirthField;
    @FXML
    private TextField nationalityField;
    @FXML
    private TextField phoneNumberField;
    @FXML
    private TextArea diseaseReportField;
    @FXML
    private Label feedbackLabel;

    private ImmigrantUser currentUser; 

    //make sure that the user is correct for the screen
    public void setCurrentUser(ImmigrantUser currentUser) {
        this.currentUser = currentUser;
    }

    //handle form submission and verify inputs
    @FXML
    public void handleSubmitForm(ActionEvent event) {
        if (fullNameField.getText().isEmpty() || dateOfBirthField.getText().isEmpty() ||
            nationalityField.getText().isEmpty() || phoneNumberField.getText().isEmpty() ||
            diseaseReportField.getText().isEmpty()) {
            feedbackLabel.setText("All fields are required, please fill in all details.");
            return;
        }

        if (!dateOfBirthField.getText().matches("\\d{2}/\\d{2}/\\d{4}")) {
            feedbackLabel.setText("Date of birth must be in the format MM/DD/YYYY.");
            return;
        }

        // Validate phone number 
        if (!phoneNumberField.getText().matches("\\d{10}")) {
            feedbackLabel.setText("Phone number must be 10 digits.");
            return;
        }


        //create new form store in database
        Form newForm = new Form(fullNameField.getText(), dateOfBirthField.getText(), nationalityField.getText(), currentUser.getUserID(), diseaseReportField.getText());
        newForm.setDiseaseName(diseaseReportField.getText()); 

        DatabaseService.getInstance().saveForm(newForm);

        currentUser.reportDisease(newForm); 

        //change to user portal UI
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/UserPortal.fxml"));
            Parent root = loader.load();
            UserPortalController controller = loader.getController();
            controller.setCurrentUser(currentUser); 

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();


            feedbackLabel.setText("Form submitted successfully.");
        } catch (IOException e) {
            e.printStackTrace();
            feedbackLabel.setText("Error loading the next page: " + e.getMessage());
        }
    }

    //if user presses cancel go back to user portal and dont save any form info
    @FXML
    public void handleCancel(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/UserPortal.fxml"));
            Parent root = loader.load();

            UserPortalController controller = loader.getController();
            controller.setCurrentUser(currentUser); 

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }

}
