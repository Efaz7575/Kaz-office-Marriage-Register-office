package com.example.kazioffice.KaziHassan;

import javafx.event.ActionEvent;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;

public class ApproveMarriageApplicationController
{
    @javafx.fxml.FXML
    private ListView<String> documentsListView;
    @javafx.fxml.FXML
    private ListView<String> pendingapplicationlistview;
    @javafx.fxml.FXML
    private TextArea WITNESSINFORMATIONtextarea;

    @javafx.fxml.FXML
    public void initialize() {

    }

    @javafx.fxml.FXML
    public void registrationDatePicker(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleBackToHomebutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleAPPROVEAPPLICATIONbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleClearFormbutton(ActionEvent actionEvent) {
    }

    public ApproveMarriageApplicationController(ListView documentsListView, ListView pendingapplicationlistview, TextArea WITNESSINFORMATIONtextarea) {
        this.documentsListView = documentsListView;
        this.pendingapplicationlistview = pendingapplicationlistview;
        this.WITNESSINFORMATIONtextarea = WITNESSINFORMATIONtextarea;
    }

    public ListView getDocumentsListView() {
        return documentsListView;
    }

    public void setDocumentsListView(ListView documentsListView) {
        this.documentsListView = documentsListView;
    }

    public ListView getPendingapplicationlistview() {
        return pendingapplicationlistview;
    }

    public void setPendingapplicationlistview(ListView pendingapplicationlistview) {
        this.pendingapplicationlistview = pendingapplicationlistview;
    }

    public TextArea getWITNESSINFORMATIONtextarea() {
        return WITNESSINFORMATIONtextarea;
    }

    public void setWITNESSINFORMATIONtextarea(TextArea WITNESSINFORMATIONtextarea) {
        this.WITNESSINFORMATIONtextarea = WITNESSINFORMATIONtextarea;
    }

    @Override
    public String toString() {
        return "ApproveMarriageApplicationController{" +
                "documentsListView=" + documentsListView +
                ", pendingapplicationlistview=" + pendingapplicationlistview +
                ", WITNESSINFORMATIONtextarea=" + WITNESSINFORMATIONtextarea +
                '}';
    }
}