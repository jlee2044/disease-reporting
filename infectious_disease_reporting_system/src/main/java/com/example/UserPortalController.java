package com.example;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.TreeItemPropertyValueFactory;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.scene.layout.VBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.layout.HBox;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import java.util.List;
import javafx.scene.layout.GridPane;
import javafx.geometry.Insets;
import java.util.Optional;
import java.time.LocalDateTime;



public class UserPortalController {

    @FXML
    private Label headerLabel;

    @FXML
    private TreeTableView<FormDetail> treeTableView;

    @FXML
    private TreeTableColumn<FormDetail, String> formsColumn;

    @FXML
    private TreeTableColumn<FormDetail, HBox> actionsColumn;

    private User currentUser;

    public void setCurrentUser(User user) {
        this.currentUser = user;
        updateFormTableView();
    }

    //initialize rthe table and children
    @FXML
    public void initialize() {
        formsColumn.setCellValueFactory(new TreeItemPropertyValueFactory<>("detail"));
        actionsColumn.setCellValueFactory(new TreeItemPropertyValueFactory<>("action"));
        treeTableView.setRoot(new TreeItem<>(new FormDetail("Forms", new HBox())));
        treeTableView.setShowRoot(false);
    }

    //update the table if needed
    private void updateFormTableView() {
        ObservableList<TreeItem<FormDetail>> formItems = FXCollections.observableArrayList();
        
        //get the forms from the database
        List<Form> forms = DatabaseService.getInstance().getFormsByUserId(currentUser.getUserID());

        //populate the table with form values from databse
        for (Form form : forms) {
            HBox formActions = createFormActions(form);
            TreeItem<FormDetail> formItem = new TreeItem<>(new FormDetail("Form ID: " + form.getFormID(), formActions));
            formItem.getChildren().addAll(
                new TreeItem<>(new FormDetail("Full Name: " + form.getFullName(), createEditButton(form, "Full Name"))),
                new TreeItem<>(new FormDetail("Nationality: " + form.getNationality(), createEditButton(form, "Nationality"))),
                new TreeItem<>(new FormDetail("Disease Name: " + form.getDiseaseName(), createEditButton(form, "Disease Name"))),
                new TreeItem<>(new FormDetail("Status: " + form.getStatus(), null)),
                new TreeItem<>(new FormDetail("Date Submitted: " + form.getDateSubmitted().toString(), null))
            );
            formItems.add(formItem);
        }
        TreeItem<FormDetail> root = new TreeItem<>(new FormDetail("Forms", null));
        root.getChildren().addAll(formItems);
        treeTableView.setRoot(root);
    }

        //action bot for deleting a form creation
    private HBox createFormActions(Form form) {
        Button deleteButton = new Button("Delete");
        deleteButton.setOnAction(event -> deleteForm(form));
        return new HBox(5, deleteButton);
    }

    //action buttion for edit the form creation
    private HBox createEditButton(Form form, String field) {
        Button editButton = new Button("Edit");
        editButton.setOnAction(event -> editField(form, field));
        return new HBox(5, editButton);
    }

    //method for deleting the form
    private void deleteForm(Form form) {
        DatabaseService.getInstance().deleteForm(form);
        updateFormTableView();
    }

    //method for editing the form
    private void editField(Form form, String field) {
        Dialog<String> dialog = new Dialog<>();
        dialog.setTitle("Edit Form");
        dialog.setHeaderText("Edit " + field);
    
        ButtonType saveButtonType = new ButtonType("Save", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);
    
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 150, 10, 10));
    
        TextField textField = new TextField(getFieldValue(form, field));
        grid.add(new Label(""), 0, 0);
        grid.add(textField, 1, 0);
    
        dialog.getDialogPane().setContent(grid);
    
        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == saveButtonType) {
                return textField.getText();
            }
            return null;
        });
    

        Optional<String> result = dialog.showAndWait();
    
        result.ifPresent(newValue -> {
            setFieldValue(form, field, newValue); 
            updateFormTableView(); 
        });
    }
    
    //getters and setters for the fields
    private String getFieldValue(Form form, String field) {
        switch (field) {
            case "Disease Name": return form.getDiseaseName();
            default: return "";
        }
    }
    
    private void setFieldValue(Form form, String field, String value) {
        switch (field) {
            case "Full Name":
                form.setFullName(value);
                break;
            case "Nationality":
                form.setNationality(value);
                break;
            case "Disease Name":
                form.setDiseaseName(value);
                break;
            default:
                System.out.println("Field not found");
                break;
        }
    }
    
    //inner class for the tree table
    public class FormDetail {
        private final StringProperty detail;
        private final ObjectProperty<HBox> action;
    
        public FormDetail(String detail, HBox action) {
            this.detail = new SimpleStringProperty(detail);
            this.action = new SimpleObjectProperty<>(action);
        }

        public StringProperty detailProperty() {
            return detail;
        }

        public ObjectProperty<HBox> actionProperty() { 
            return action;
        }
    
        public String getDetail() {
            return detail.get();
        }
    
        public void setDetail(String detail) {
            this.detail.set(detail);
        }
    
        public HBox getAction() {
            return action.get();
        }
    
        public void setAction(HBox action) {
            this.action.set(action);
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

    @FXML
    void handleNotifications(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/Notifications.fxml"));
            Parent root = loader.load();
            NotificationsController notificationsController = loader.getController();
            notificationsController.setCurrentUser((ImmigrantUser) this.currentUser);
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
}
