package com.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.Node;
import javafx.event.ActionEvent;

public class FormInputController {

    @FXML
    private TextField newUsernameField;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField newPasswordField;

    @FXML
    private Label creationMessage;

    @FXML
    public void handleDocumentUpload() {
        String username = newUsernameField.getText();
        String email = emailField.getText();
        String password = newPasswordField.getText();
        
        if(username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            creationMessage.setText("Please fill in all fields.");
        } else {
            creationMessage.setText("Account created for " + username + "!");
        }
    }

    @FXML
    public void handleUserOptionsPortal(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/UserOptionsPortal.fxml")); 
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();  
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}