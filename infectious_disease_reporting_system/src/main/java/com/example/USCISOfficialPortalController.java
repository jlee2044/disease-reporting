package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.control.TreeItem;
import javafx.scene.control.cell.TreeItemPropertyValueFactory;

public class USCISOfficialPortalController {

    @FXML
    private TreeTableView<SubmissionDetail> treeTableView;

    @FXML
    private TreeTableColumn<SubmissionDetail, String> formsColumn;

    @FXML
    private TreeTableColumn<SubmissionDetail, String> actionsColumn;

    @FXML
    public void initialize() {
        // Set up the columns
        formsColumn.setCellValueFactory(new TreeItemPropertyValueFactory<>("detail"));
        actionsColumn.setCellValueFactory(new TreeItemPropertyValueFactory<>("action"));

        // Create a root item (it will be hidden)
        TreeItem<SubmissionDetail> rootItem = new TreeItem<>(new SubmissionDetail("Root", ""));
        treeTableView.setRoot(rootItem);
        treeTableView.setShowRoot(false);

        // Populate the tree
        populateTree(rootItem);

        // Set cell factory for actions
        setupActionsColumn();
    }

    private void populateTree(TreeItem<SubmissionDetail> root) {
        // Example data setup
        TreeItem<SubmissionDetail> aNumberItem = new TreeItem<>(new SubmissionDetail("A123456789", ""));
        TreeItem<SubmissionDetail> formItem = new TreeItem<>(new SubmissionDetail("Form XYZ", ""));
        TreeItem<SubmissionDetail> detailItem = new TreeItem<>(new SubmissionDetail("Submitted on 01/01/2024 by John Doe, USA, +1234567890, Reported: XYZ", ""));

        aNumberItem.getChildren().add(formItem);
        formItem.getChildren().add(detailItem);
        root.getChildren().add(aNumberItem);

        // More items can be added similarly
    }

    private void setupActionsColumn() {
        actionsColumn.setCellFactory(column -> new TreeTableCell<SubmissionDetail, String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    HBox actionsBox = new HBox(10);
                    Button approveButton = new Button("Approve");
                    Button denyButton = new Button("Deny");
                    Button contactButton = new Button("Contact");

                    // Set actions or event handlers
                    approveButton.setOnAction(event -> handleApprove(getTreeTableRow().getItem()));
                    denyButton.setOnAction(event -> handleDeny(getTreeTableRow().getItem()));
                    contactButton.setOnAction(event -> handleContact(getTreeTableRow().getItem()));

                    actionsBox.getChildren().addAll(approveButton, denyButton, contactButton);
                    setGraphic(actionsBox);
                }
            }
        });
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

    class SubmissionDetail {
        private String detail;
        private String action;

        public SubmissionDetail(String detail, String action) {
            this.detail = detail;
            this.action = action;
        }

        public String getDetail() {
            return detail;
        }

        public void setDetail(String detail) {
            this.detail = detail;
        }

        public String getAction() {
            return action;
        }

        public void setAction(String action) {
            this.action = action;
        }
    }
}
