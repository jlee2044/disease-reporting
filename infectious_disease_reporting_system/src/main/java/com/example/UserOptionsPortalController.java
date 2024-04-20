package com.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;


public class UserOptionsPortalController {

    @FXML
    private Label headerLabel;

    @FXML
    private Button reportDiseaseButton;

    @FXML
    private Button userPortalButton;

    @FXML
    private Button loginButton;

    /* @FXML
    public void initialize() {
        // Initialization code can go here
        // For example, setting the text of the header label:
        headerLabel.setText("Choose Option");
    } */
    private User currentUser;

    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    @FXML
    public void handleLogin(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/Login.fxml")); 
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();  
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleFormInput(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/FormInput.fxml")); 
            Parent root = loader.load();

            FormInputController formInputController = loader.getController();
            formInputController.setCurrentUser((ImmigrantUser) this.currentUser);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();  
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void handleCreateUserPortal(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/UserPortal.fxml")); 
            Parent root = loader.load();

            UserPortalController userPortalController = loader.getController();
            userPortalController.setCurrentUser((ImmigrantUser) this.currentUser);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();  
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        } 
    }
}
