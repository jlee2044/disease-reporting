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
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.Parent;
import java.util.List;
import java.util.Optional;
import java.time.LocalDateTime;


public class USCISOfficialPortalController {

    @FXML
    private TreeTableView<SubmissionDetail> treeTableView;

    @FXML
    private TreeTableColumn<SubmissionDetail, String> formsColumn;

    @FXML
    private TreeTableColumn<SubmissionDetail, String> actionsColumn;

    private User currentUser;

    private DatabaseService databaseService = DatabaseService.getInstance();

    public void setCurrentUser(User user) {
        this.currentUser = user;
        TreeItem<SubmissionDetail> rootItem = new TreeItem<>(new SubmissionDetail("Root", ""));
        treeTableView.setRoot(rootItem);
        populateTree(rootItem);
    }

    @FXML
    public void initialize() {
        formsColumn.setCellValueFactory(cellData -> cellData.getValue().getValue().detailProperty());
        actionsColumn.setCellValueFactory(cellData -> cellData.getValue().getValue().actionProperty());

        TreeItem<SubmissionDetail> rootItem = new TreeItem<>(new SubmissionDetail("Root", ""));
        treeTableView.setRoot(rootItem);
        treeTableView.setShowRoot(false);

        populateTree(rootItem);
        setupActionsColumn();
    }

    private void populateTree(TreeItem<SubmissionDetail> root) {
        List<Form> forms = DatabaseService.getInstance().getAllForms();
        System.out.println("Number of forms fetched: " + forms.size());  // Debug statement to check how many forms are fetched
    
        for (Form form : forms) {
            System.out.println("Form ID: " + form.getFormID() + ", User ID: " + form.getUserID());  // More detailed output for each form
    
            TreeItem<SubmissionDetail> formItem = new TreeItem<>(new SubmissionDetail("Form ID: " + form.getFormID(), ""));
            root.getChildren().add(formItem);
    
            formItem.getChildren().add(new TreeItem<>(new SubmissionDetail("Full Name: " + form.getFullName(), "")));
            formItem.getChildren().add(new TreeItem<>(new SubmissionDetail("Nationality: " + form.getNationality(), "")));
            formItem.getChildren().add(new TreeItem<>(new SubmissionDetail("Disease Name: " + form.getDiseaseName(), "")));
            formItem.getChildren().add(new TreeItem<>(new SubmissionDetail("Status: " + form.getStatus(), "")));
            formItem.getChildren().add(new TreeItem<>(new SubmissionDetail("Submitted on: " + form.getDateSubmitted().toString(), "")));
        }
    }
    
    
    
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
                //Check if this is a direct child of the root item
                if (treeItem != null && treeItem.getParent() != null && treeItem.getParent().getParent() == null) {
                    HBox actionsBox = new HBox(10);
                    
                    //Create and style the buttons
                    Button approveButton = createButtonWithIcon("/com/example/images/approve.png");
                    Button denyButton = createButtonWithIcon("/com/example/images/deny.png");
                    Button contactButton = createButtonWithIcon("/com/example/images/contact.png");
                    
                    //Set the action handlers for the buttons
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

    private void updateTree() {
        populateTree(treeTableView.getRoot());
    }
    
    private Button createButtonWithIcon(String imagePath) {
        ImageView icon = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
        icon.setFitHeight(16); 
        icon.setFitWidth(16); 
        Button button = new Button("", icon);
        button.setStyle("-fx-background-color: transparent;");
        return button;
    }
    

    private void handleApprove(SubmissionDetail detail) {
        Form form = databaseService.getFormById(Integer.parseInt(detail.getDetail().split(" ")[2]));
        form.setStatus("Approved");
        updateTree();
        User user = databaseService.getUserById(form.getUserID());
        sendNotification(user, "Your form with ID " + form.getFormID() + " has been approved.");
    }
    
    private void handleDeny(SubmissionDetail detail) {
        Form form = databaseService.getFormById(Integer.parseInt(detail.getDetail().split(" ")[2]));
        form.setStatus("Denied");
        updateTree();
        User user = databaseService.getUserById(form.getUserID());
        sendNotification(user, "Your form with ID " + form.getFormID() + " has been denied.");
    }
    
    private void handleContact(SubmissionDetail detail) {
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("Send Message");
        dialog.setHeaderText("Send a custom message to the user");
        dialog.setContentText("Message:");
        Optional<String> result = dialog.showAndWait();
        result.ifPresent(message -> {
            Form form = databaseService.getFormById(Integer.parseInt(detail.getDetail().split(" ")[2]));
            User user = databaseService.getUserById(form.getUserID());
            sendNotification(user, message);
        });
    }
    
    private void sendNotification(User user, String message) {
        LocalDateTime now = LocalDateTime.now();
        Notification notification = new Notification(user.getUserID(), message, now);
        databaseService.addNotification(user.getUserID(), notification);
        if (user instanceof ImmigrantUser) {
            ((ImmigrantUser) user).receiveUpdate(notification);
        }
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

    public static class SubmissionDetail {
        private StringProperty detail;
        private StringProperty action;

        public SubmissionDetail(String detail, String action) {
            this.detail = new SimpleStringProperty(this, "detail", detail);
            this.action = new SimpleStringProperty(this, "action", action);
        }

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
