package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.TreeItemPropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.time.LocalDateTime;
import java.util.Optional;

public class USCISOfficialPortalController {

    @FXML
    private TreeTableView<SubmissionDetail> treeTableView;
    @FXML
    private TreeTableColumn<SubmissionDetail, String> formsColumn;
    @FXML
    private TreeTableColumn<SubmissionDetail, String> actionsColumn;

    private User currentUser;
    private DatabaseService databaseService = DatabaseService.getInstance();
    private Map<Integer, TreeItem<SubmissionDetail>> formTreeItems = new HashMap<>();

    //initialize the tree
    @FXML
    public void initialize() {
        formsColumn.setCellValueFactory(new TreeItemPropertyValueFactory<>("detail"));
        actionsColumn.setCellValueFactory(new TreeItemPropertyValueFactory<>("action"));

        TreeItem<SubmissionDetail> rootItem = new TreeItem<>(new SubmissionDetail("Root", ""));
        treeTableView.setRoot(rootItem);
        treeTableView.setShowRoot(false);

        populateTree(rootItem);
        setupActionsColumn();
    }

    //make sure that the current user is the user
    public void setCurrentUser(User user) {
        this.currentUser = user;
    }

    //populate the tree with all of the user forms
    private void populateTree(TreeItem<SubmissionDetail> root) {
        List<Form> forms = databaseService.getAllForms();
        for (Form form : forms) {
            TreeItem<SubmissionDetail> formItem = new TreeItem<>(new SubmissionDetail("Form ID: " + form.getFormID() + ", Status: " + form.getStatus(), ""));
            root.getChildren().add(formItem);
            formTreeItems.put(form.getFormID(), formItem);
    
            formItem.getChildren().add(new TreeItem<>(new SubmissionDetail("Full Name: " + form.getFullName(), "")));
            formItem.getChildren().add(new TreeItem<>(new SubmissionDetail("Nationality: " + form.getNationality(), "")));
            formItem.getChildren().add(new TreeItem<>(new SubmissionDetail("Disease Name: " + form.getDiseaseName(), "")));
            formItem.getChildren().add(new TreeItem<>(new SubmissionDetail("Submitted on: " + form.getDateSubmitted().toString(), "")));
        }
    }
    
    //update the form tree is any upates are needed
    private void updateFormTreeItem(Form form) {
        TreeItem<SubmissionDetail> item = formTreeItems.get(form.getFormID());
        if (item != null) {
            item.setValue(new SubmissionDetail("Form ID: " + form.getFormID() + ", Status: " + form.getStatus(), ""));
        }
    }

    //update the form status to approved
    private void handleApprove(SubmissionDetail detail) {
        int formId = Integer.parseInt(detail.getDetail().split(": ")[1].split(",")[0].trim());
        Form form = databaseService.getFormById(formId);
        form.setStatus("Approved");
        databaseService.saveForm(form);
        updateFormTreeItem(form);
        sendNotificationAndUpdateUser(form);
    }

    //update the form status to denied
    private void handleDeny(SubmissionDetail detail) {
        int formId = Integer.parseInt(detail.getDetail().split(": ")[1].split(",")[0].trim());
        Form form = databaseService.getFormById(formId);
        form.setStatus("Denied");
        databaseService.saveForm(form);
        updateFormTreeItem(form);
        sendNotificationAndUpdateUser(form);
    }

    //sends the notification to the users notifications
    private void sendNotificationAndUpdateUser(Form form) {
        User user = databaseService.getUserById(form.getUserID());
        String message = "Your form with ID " + form.getFormID() + " has been " + form.getStatus() + ".";
        Notification notification = new Notification(user.getUserID(), message, LocalDateTime.now());
        databaseService.addNotification(user.getUserID(), notification);
    }

    //custom message to user UI
    private void handleContact(SubmissionDetail detail) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Custom Notification");
        dialog.setHeaderText("Send a custom message to the user");
        dialog.setContentText("Enter your message:");
        Optional<String> result = dialog.showAndWait();
        result.ifPresent(message -> {
            int formId = Integer.parseInt(detail.getDetail().split(": ")[1].split(",")[0].trim());
            Form form = databaseService.getFormById(formId);
            sendCustomNotification(form.getUserID(), message);
        });
    }

    //send notification methos
    private void sendCustomNotification(int userId, String message) {
        Notification notification = new Notification(userId, message, LocalDateTime.now());
        databaseService.addNotification(userId, notification);
    }

    //sets up the buttons for each form
    private void setupActionsColumn() {
        actionsColumn.setCellFactory(column -> new TreeTableCell<SubmissionDetail, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                    return;
                }
                TreeItem<SubmissionDetail> treeItem = getTreeTableRow().getTreeItem();
                if (treeItem != null && treeItem.getParent() != null && treeItem.getParent().getParent() == null) {
                    HBox actionsBox = new HBox(10);
                    Button approveButton = createButtonWithIcon("/com/example/images/approve.png");
                    Button denyButton = createButtonWithIcon("/com/example/images/deny.png");
                    Button contactButton = createButtonWithIcon("/com/example/images/contact.png");
                    approveButton.setOnAction(event -> handleApprove(treeItem.getValue()));
                    denyButton.setOnAction(event -> handleDeny(treeItem.getValue()));
                    contactButton.setOnAction(event -> handleContact(treeItem.getValue()));
                    actionsBox.getChildren().addAll(approveButton, denyButton, contactButton);
                    setGraphic(actionsBox);
                } else {
                    setGraphic(null);
                }
            }
        });
    }

    //creates the approve, deny, message buttons
    private Button createButtonWithIcon(String imagePath) {
        ImageView icon = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
        icon.setFitHeight(16);
        icon.setFitWidth(16);
        Button button = new Button("", icon);
        button.setStyle("-fx-background-color: transparent;");
        return button;
    }

    //if the user clicks back to login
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

    //inner class to handle the submission detail for the tree
    public static class SubmissionDetail {
        private StringProperty detail;
        private StringProperty action;

        public SubmissionDetail(String detail, String action) {
            this.detail = new SimpleStringProperty(detail);
            this.action = new SimpleStringProperty(action);
        }

        //getters and setters methods
        public String getDetail() {
            return detail.get();
        }

        public StringProperty detailProperty() {
            return detail;
        }

        public void setDetail(String detail) {
            this.detail.set(detail);
        }

        public String getAction() {
            return action.get();
        }

        public StringProperty actionProperty() {
            return action;
        }

        public void setAction(String action) {
            this.action.set(action);
        }
    }
}
