package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private TextField passwordField;

    @FXML
    private Label feedbackLabel;

    private DatabaseService databaseService = DatabaseService.getInstance();

    @FXML
    private void handleLogin(ActionEvent event) {
        String username = usernameField.getText();
        String password = passwordField.getText();
    
        User user = databaseService.getUserByUsername(username);
        if (user != null) {
            if (user.checkPassword(password)) {
                FXMLLoader loader = new FXMLLoader(); 
                // Check user permissions to determine which portal to open
                switch (user.getPermission()) {
                    case 1: // USCIS official
                        loader.setLocation(getClass().getResource("/com/example/USCISOfficialPortal.fxml"));
                        break;
                    case 0: // Regular user
                        loader.setLocation(getClass().getResource("/com/example/UserPortal.fxml"));
                        break;
                    default:
                        feedbackLabel.setText("No valid permission set for this user.");
                        return;
                }
                try {
                    Parent root = loader.load();
                    Object controller = loader.getController();
                    if (controller instanceof USCISOfficialPortalController) {
                        ((USCISOfficialPortalController) controller).setCurrentUser((USCISOfficial) user);
                    } else if (controller instanceof UserPortalController) {
                        ((UserPortalController) controller).setCurrentUser((ImmigrantUser) user);
                    }
                    Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
                    stage.setScene(new Scene(root));
                    stage.show();
                } catch (IOException e) {
                    e.printStackTrace();
                    feedbackLabel.setText("Error loading the scene: " + e.getMessage());
                }
            } else {
                //if the password is wrong, show to user
                feedbackLabel.setText("Incorrect password.");
            }
        } else {
            //of username is wrong, show to user
            feedbackLabel.setText("Username does not exist.");
        }
    }
    

    @FXML
    private void handleCreateAccountAction(ActionEvent event) {
        switchScene(event, "/com/example/CreateAccount.fxml");
    }

    private void switchScene(ActionEvent event, String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile));
            Parent parent = loader.load();

            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();
            Scene scene = new Scene(parent);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            feedbackLabel.setText("Error loading the scene: " + e.getMessage());
        }
    }
}
