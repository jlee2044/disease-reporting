package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeTableColumn;
import javafx.scene.control.TreeTableView;
import javafx.scene.control.cell.TreeItemPropertyValueFactory;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import java.io.IOException;
import java.util.List;
import java.time.LocalDateTime;
import com.example.Notification; 

public class NotificationsController {

    @FXML
    private TreeTableView<Notification> notificationsTable;
    @FXML
    private TreeTableColumn<Notification, LocalDateTime> dateColumn;
    @FXML
    private TreeTableColumn<Notification, String> messageColumn;

    private User currentUser;

    @FXML
    public void initialize() {
        setupColumns();
    }

    //sets up the tree columns
    private void setupColumns() {
        dateColumn.setCellValueFactory(new TreeItemPropertyValueFactory<>("date"));
        messageColumn.setCellValueFactory(new TreeItemPropertyValueFactory<>("message"));
    }

    //sets the current user
    public void setCurrentUser(ImmigrantUser user) {
        this.currentUser = user;
        loadNotifications(); 
    }

    //popiulates the notifications tree
    private void loadNotifications() {
        TreeItem<Notification> root = new TreeItem<>();
        notificationsTable.setRoot(root);
        notificationsTable.setShowRoot(false);
    
        if (currentUser instanceof ImmigrantUser) {
            List<Notification> notifications = DatabaseService.getInstance().getNotificationsByUserId(currentUser.getUserID());
    
            for (Notification notification : notifications) {
                TreeItem<Notification> notificationItem = new TreeItem<>(notification);
                root.getChildren().add(notificationItem);
            }
        }
    }
    
    //send the user to login page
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

    //send the user to their portal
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