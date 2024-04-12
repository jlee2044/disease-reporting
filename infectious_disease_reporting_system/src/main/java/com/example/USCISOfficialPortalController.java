package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.TreeItemPropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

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
        TreeItem<SubmissionDetail> aNumberItem = new TreeItem<>(new SubmissionDetail("A123456789", ""));
        
        TreeItem<SubmissionDetail> formItem = new TreeItem<>(new SubmissionDetail("Form 1", ""));
        aNumberItem.getChildren().add(formItem);
        
        TreeItem<SubmissionDetail> dateItem = new TreeItem<>(new SubmissionDetail("Submitted on 01/01/2024", ""));
        TreeItem<SubmissionDetail> submitterItem = new TreeItem<>(new SubmissionDetail("Name: John Doe", ""));
        TreeItem<SubmissionDetail> locationItem = new TreeItem<>(new SubmissionDetail("Nationality: USA", ""));
        TreeItem<SubmissionDetail> phoneItem = new TreeItem<>(new SubmissionDetail("Phone number: +1234567890", ""));
        TreeItem<SubmissionDetail> reportItem = new TreeItem<>(new SubmissionDetail("Reported dissease: cholera", ""));
        
        formItem.getChildren().addAll(dateItem, submitterItem, locationItem, phoneItem, reportItem);
        
        root.getChildren().add(aNumberItem);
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
                // Check if this is a direct child of the root item
                if (treeItem != null && treeItem.getParent() != null && treeItem.getParent().getParent() == null) {
                    HBox actionsBox = new HBox(10);
                    
                    // Create and style the buttons
                    Button approveButton = createButtonWithIcon("/com/example/images/approve.png");
                    Button denyButton = createButtonWithIcon("/com/example/images/deny.png");
                    Button contactButton = createButtonWithIcon("/com/example/images/contact.png");
                    
                    // Set the action handlers for the buttons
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
        icon.setFitHeight(16); // Icon height
        icon.setFitWidth(16); // Icon width
        Button button = new Button("", icon);
        button.setStyle("-fx-background-color: transparent;");
        return button;
    }
    

    private void handleApprove(SubmissionDetail detail) {
        System.out.println("Approved: " + detail.getDetail());
        // Implement approval logic
    }

    private void handleDeny(SubmissionDetail detail) {
        System.out.println("Denied: " + detail.getDetail());
        // Implement denial logic
    }

    private void handleContact(SubmissionDetail detail) {
        System.out.println("Contact: " + detail.getDetail());
        // Implement contact logic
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
