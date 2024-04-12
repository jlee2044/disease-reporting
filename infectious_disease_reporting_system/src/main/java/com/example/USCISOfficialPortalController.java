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

public class USCISOfficialPortalController {

    @FXML
    private TreeTableView<SubmissionDetail> treeTableView;

    @FXML
    private TreeTableColumn<SubmissionDetail, String> formsColumn;

    @FXML
    private TreeTableColumn<SubmissionDetail, String> actionsColumn;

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
        // First A number
        TreeItem<SubmissionDetail> aNumberItem1 = new TreeItem<>(new SubmissionDetail("A123456789", ""));
        TreeItem<SubmissionDetail> formItem1 = new TreeItem<>(new SubmissionDetail("Form 1", ""));
        aNumberItem1.getChildren().add(formItem1);
        
        TreeItem<SubmissionDetail> dateItem1 = new TreeItem<>(new SubmissionDetail("Submitted on 01/01/2024", ""));
        TreeItem<SubmissionDetail> submitterItem1 = new TreeItem<>(new SubmissionDetail("Name: John Doe", ""));
        TreeItem<SubmissionDetail> locationItem1 = new TreeItem<>(new SubmissionDetail("Nationality: USA", ""));
        TreeItem<SubmissionDetail> phoneItem1 = new TreeItem<>(new SubmissionDetail("Phone number: +1234567890", ""));
        TreeItem<SubmissionDetail> reportItem1 = new TreeItem<>(new SubmissionDetail("Reported disease: Cholera", ""));
        formItem1.getChildren().addAll(dateItem1, submitterItem1, locationItem1, phoneItem1, reportItem1);
    
        // Second A number
        TreeItem<SubmissionDetail> aNumberItem2 = new TreeItem<>(new SubmissionDetail("A987654321", ""));
        TreeItem<SubmissionDetail> formItem2 = new TreeItem<>(new SubmissionDetail("Form 2", ""));
        aNumberItem2.getChildren().add(formItem2);
    
        TreeItem<SubmissionDetail> dateItem2 = new TreeItem<>(new SubmissionDetail("Submitted on 02/02/2024", ""));
        TreeItem<SubmissionDetail> submitterItem2 = new TreeItem<>(new SubmissionDetail("Name: Jane Smith", ""));
        TreeItem<SubmissionDetail> locationItem2 = new TreeItem<>(new SubmissionDetail("Nationality: Canada", ""));
        TreeItem<SubmissionDetail> phoneItem2 = new TreeItem<>(new SubmissionDetail("Phone number: +1987654321", ""));
        TreeItem<SubmissionDetail> reportItem2 = new TreeItem<>(new SubmissionDetail("Reported disease: Typhoid", ""));
        formItem2.getChildren().addAll(dateItem2, submitterItem2, locationItem2, phoneItem2, reportItem2);
    
        root.getChildren().addAll(aNumberItem1, aNumberItem2);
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
    
    private Button createButtonWithIcon(String imagePath) {
        ImageView icon = new ImageView(new Image(getClass().getResourceAsStream(imagePath)));
        icon.setFitHeight(16); 
        icon.setFitWidth(16); 
        Button button = new Button("", icon);
        button.setStyle("-fx-background-color: transparent;");
        return button;
    }
    

    private void handleApprove(SubmissionDetail detail) {
        System.out.println("Approved: " + detail.getDetail());
        // need to implement
    }

    private void handleDeny(SubmissionDetail detail) {
        System.out.println("Denied: " + detail.getDetail());
        // need to implement
    }

    private void handleContact(SubmissionDetail detail) {
        System.out.println("Contact: " + detail.getDetail());
        // need to implement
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
