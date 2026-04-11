package com.example.kazioffice.RecordsOfficerHassan;

public class UpdateStatusofApplicationsController
{
    @javafx.fxml.FXML
    private Label applicantstatuslistview;
    @javafx.fxml.FXML
    private TextArea ApplicationDetailsarea;
    @javafx.fxml.FXML
    private TextArea commentsArea;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleAPPROVEDBYKAZIbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleRESETbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleFINALIZEDbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleDOCUMENTSVERIFIEDbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleUPDATESTATUSbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleREJECTEDbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleBackToHomebutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handlrDOCUMENTSREQUESTEDbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handlePENDINGAPPROVALbutton(ActionEvent actionEvent) {
    }

    public UpdateStatusofApplicationsController(Label applicantstatuslistview, TextArea applicationDetailsarea, TextArea commentsArea) {
        this.applicantstatuslistview = applicantstatuslistview;
        ApplicationDetailsarea = applicationDetailsarea;
        this.commentsArea = commentsArea;
    }

    public Label getApplicantstatuslistview() {
        return applicantstatuslistview;
    }

    public void setApplicantstatuslistview(Label applicantstatuslistview) {
        this.applicantstatuslistview = applicantstatuslistview;
    }

    public TextArea getApplicationDetailsarea() {
        return ApplicationDetailsarea;
    }

    public void setApplicationDetailsarea(TextArea applicationDetailsarea) {
        ApplicationDetailsarea = applicationDetailsarea;
    }

    public TextArea getCommentsArea() {
        return commentsArea;
    }

    public void setCommentsArea(TextArea commentsArea) {
        this.commentsArea = commentsArea;
    }


    @Override
    public String toString() {
        return "UpdateStatusofApplicationsController{" +
                "applicantstatuslistview=" + applicantstatuslistview +
                ", ApplicationDetailsarea=" + ApplicationDetailsarea +
                ", commentsArea=" + commentsArea +
                '}';
    }
}