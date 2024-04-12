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
    private TextField usernameField; 

    @FXML
    private TextField passwordField; 

    @FXML
    private void handleCreateAccountAction(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/CreateAccount.fxml"));
            Parent createAccountParent = loader.load();

            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

            Scene createAccountScene = new Scene(createAccountParent);
            stage.setScene(createAccountScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            // Handle the exception
        }
    }

    @FXML
    private void handleCreateUSCISOfficialPortal(ActionEvent event) {
        System.out.println("Attempting to open USCIS Official Portal");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/USCISOfficialPortal.fxml"));
            Parent uscisOfficialPortalParent = loader.load();

            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

            Scene uscisOfficialPortalScene = new Scene(uscisOfficialPortalParent);
            stage.setScene(uscisOfficialPortalScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println("Error loading USCIS Official Portal: ");
            // Handle the exception
        }
    }

    @FXML
    private void handleLogin(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/UserOptionsPortal.fxml"));
            Parent createLoginParent = loader.load();

            Stage stage = (Stage)((Node)event.getSource()).getScene().getWindow();

            Scene createLoginScene = new Scene(createLoginParent);
            stage.setScene(createLoginScene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            // Handle the exception
        }
    }
}
