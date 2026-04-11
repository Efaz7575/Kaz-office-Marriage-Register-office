package com.example.kazioffice.KaziHassan;

import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

public class ViewPendingMarriageApplicationsController
{
    @javafx.fxml.FXML
    private TableColumn ApplicantIDcol;
    @javafx.fxml.FXML
    private TableColumn SubmissionDatecol;
    @javafx.fxml.FXML
    private TableColumn BrideNamecol;
    @javafx.fxml.FXML
    private TableView pendingapplicationstable;
    @javafx.fxml.FXML
    private TableColumn GroomNamecol;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleNextbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleViewUploadedDocumentsbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleBackToHomebutton(ActionEvent actionEvent) {
    }

    public ViewPendingMarriageApplicationsController(TableColumn applicantIDcol, TableColumn submissionDatecol, TableColumn brideNamecol, TableView pendingapplicationstable, TableColumn groomNamecol) {
        ApplicantIDcol = applicantIDcol;
        SubmissionDatecol = submissionDatecol;
        BrideNamecol = brideNamecol;
        this.pendingapplicationstable = pendingapplicationstable;
        GroomNamecol = groomNamecol;
    }

    public TableColumn getApplicantIDcol() {
        return ApplicantIDcol;
    }

    public void setApplicantIDcol(TableColumn applicantIDcol) {
        ApplicantIDcol = applicantIDcol;
    }

    public TableColumn getSubmissionDatecol() {
        return SubmissionDatecol;
    }

    public void setSubmissionDatecol(TableColumn submissionDatecol) {
        SubmissionDatecol = submissionDatecol;
    }

    public TableColumn getBrideNamecol() {
        return BrideNamecol;
    }

    public void setBrideNamecol(TableColumn brideNamecol) {
        BrideNamecol = brideNamecol;
    }

    public TableView getPendingapplicationstable() {
        return pendingapplicationstable;
    }

    public void setPendingapplicationstable(TableView pendingapplicationstable) {
        this.pendingapplicationstable = pendingapplicationstable;
    }

    public TableColumn getGroomNamecol() {
        return GroomNamecol;
    }

    public void setGroomNamecol(TableColumn groomNamecol) {
        GroomNamecol = groomNamecol;
    }

    @Override
    public String toString() {
        return "ViewPendingMarriageApplicationsController{" +
                "ApplicantIDcol=" + ApplicantIDcol +
                ", SubmissionDatecol=" + SubmissionDatecol +
                ", BrideNamecol=" + BrideNamecol +
                ", pendingapplicationstable=" + pendingapplicationstable +
                ", GroomNamecol=" + GroomNamecol +
                '}';
    }
}