package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.List;
import java.time.LocalDateTime;

public class NotificationsController {

    @FXML
    private Label headerLabel;
    @FXML
    private Button reportDiseaseButton;
    @FXML
    private Button userPortalButton;
    @FXML
    private Button loginButton;
    @FXML
    private ListView<String> notificationsList; 

    private User currentUser; 

    @FXML
    public void initialize() {
        loadNotifications();
    }

    public void setCurrentUser(ImmigrantUser user) {
        this.currentUser = user; 
    }

    private void loadNotifications() {
        if (currentUser instanceof ImmigrantUser) {
            List<Notification> notifications = DatabaseService.getInstance().getNotificationsByUserId(currentUser.getUserID());
            notificationsList.getItems().clear();
            for (Notification notification : notifications) {
                notificationsList.getItems().add(formatNotification(notification));
            }
        }
    }

    private String formatNotification(Notification notification) {
        return String.format("%s - %s", notification.getDate().toString(), notification.getMessage());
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