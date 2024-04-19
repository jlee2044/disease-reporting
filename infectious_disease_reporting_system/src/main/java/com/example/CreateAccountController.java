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
import javafx.application.Platform;

/* 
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
        String username = newUsernameField.getText();
        String email = emailField.getText();
        String password = newPasswordField.getText();
        
        if(username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            creationMessage.setText("Please fill in all fields.");
        } else {
            creationMessage.setText("Account created for " + username + "!");
        }
    }
*/


import javafx.scene.control.CheckBox;

public class CreateAccountController {

    @FXML
    private TextField usernameField;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private TextField aNumberField;

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private CheckBox uscisOfficialCheckbox;

    @FXML
    private Label creationMessage;

    private DatabaseService databaseService = DatabaseService.getInstance();

    @FXML
    public void handleCreateAccount() {
        String username = usernameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();

        int anumber = 0; // Default value if input is invalid
        if (!aNumberField.getText().isEmpty()) {
            try {
                anumber = Integer.parseInt(aNumberField.getText());
            } catch (NumberFormatException e) {
                creationMessage.setText("A-Number must be a valid number.");
                return; // Exit the method to avoid proceeding with invalid data
            }
        } else {
            creationMessage.setText("Please enter an A-Number.");
            return; // Exit the method as the necessary field is empty
        }
        
        if(firstName.isEmpty() || lastName.isEmpty() || username.isEmpty() || email.isEmpty() || password.isEmpty()) {
            creationMessage.setText("Please fill in all fields.");
            return;
        }

        if (!email.matches("^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$")) {
            creationMessage.setText("Invalid email format.");
            return;
        }

        if (password.length() < 8) {
            creationMessage.setText("Password must be at least 8 characters long.");
            return;
        }

        // Check if username is already taken
        if (databaseService.getUserByUsername(username) != null) {
            creationMessage.setText("Username already taken.");
            return;
        }

        // Determine permission based on checkbox
        int permission = uscisOfficialCheckbox.isSelected() ? 1 : 0;

        // Save the user with the specified permission
        databaseService.saveUser(firstName, lastName, username, anumber, email, password, permission);

        creationMessage.setText("Account created for " + username + "! Redirecting to login...");

        new Thread(() -> {
            try {
                Thread.sleep(2000);  // Wait for 2 seconds
                Platform.runLater(this::handleLogin);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }).start();
    }

    @FXML
    public void handleLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/Login.fxml")); 
            Parent root = loader.load();

            Stage stage = (Stage) creationMessage.getScene().getWindow(); 
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

