package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;


public class LoginController {

    @FXML
    private TextField usernameField; // Ensure fx:id matches with FXML

    @FXML
    private TextField passwordField; // Ensure fx:id matches with FXML

    @FXML
    private void handleCreateAccountAction(ActionEvent event) {
        try {
            // Load the FXML file for the Create Account scene
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/CreateAccount.fxml"));
            Parent createAccountParent = loader.load();

            // Get the current stage from the event source, which is the button
            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

            // Set the Create Account scene in the current stage
            Scene createAccountScene = new Scene(createAccountParent);
            stage.setScene(createAccountScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            // Handle the exception
        }
    }
}
