package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class CreateAccountController {

    @FXML
    private TextField newUsernameField;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField newPasswordField;

    @FXML
    private Label creationMessage;

    @FXML
    public void handleCreateAccount() {
        // Your account creation logic here
        // For example:
        String username = newUsernameField.getText();
        String email = emailField.getText();
        String password = newPasswordField.getText();
        
        if(username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            creationMessage.setText("Please fill in all fields.");
        } else {
            // Proceed with account creation
            creationMessage.setText("Account created for " + username + "!");
        }
        // Note: You should include proper validation and error handling here
    }
}
