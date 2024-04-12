package com.example;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class SubmissionDetail {
    private final SimpleStringProperty detail = new SimpleStringProperty(this, "detail");
    private final SimpleStringProperty action = new SimpleStringProperty(this, "action");

    public SubmissionDetail(String detail, String action) {
        this.detail.set(detail);
        this.action.set(action);
    }

    public String getDetail() {
        return detail.get();
    }

    public void setDetail(String detail) {
        this.detail.set(detail);
    }

    public StringProperty detailProperty() {
        return detail;
    }

    public String getAction() {
        return action.get();
    }

    public void setAction(String action) {
        this.action.set(action);
    }

    public StringProperty actionProperty() {
        return action;
    }
}
