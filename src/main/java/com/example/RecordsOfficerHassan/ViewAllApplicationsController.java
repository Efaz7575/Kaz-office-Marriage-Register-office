package com.example.kazioffice.RecordsOfficerHassan;

public class ViewAllApplicationsController
{
    @javafx.fxml.FXML
    private TableColumn ApplicantIDcol;
    @javafx.fxml.FXML
    private DatePicker Fromdatepicker;
    @javafx.fxml.FXML
    private DatePicker Todatepicker;
    @javafx.fxml.FXML
    private TableColumn MarriageDatecol;
    @javafx.fxml.FXML
    private TableColumn SubmissionDatecol;
    @javafx.fxml.FXML
    private TableColumn BrideNamecol;
    @javafx.fxml.FXML
    private TableView resulttableview;
    @javafx.fxml.FXML
    private TableColumn GroomNamecol;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleShowResultsbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleClearnameidbutton(ActionEvent actionEvent) {
    }

    public ViewAllApplicationsController(TableColumn applicantIDcol, DatePicker fromdatepicker, DatePicker todatepicker, TableColumn marriageDatecol, TableColumn submissionDatecol, TableColumn brideNamecol, TableView resulttableview, TableColumn groomNamecol) {
        ApplicantIDcol = applicantIDcol;
        Fromdatepicker = fromdatepicker;
        Todatepicker = todatepicker;
        MarriageDatecol = marriageDatecol;
        SubmissionDatecol = submissionDatecol;
        BrideNamecol = brideNamecol;
        this.resulttableview = resulttableview;
        GroomNamecol = groomNamecol;
    }

    public TableColumn getApplicantIDcol() {
        return ApplicantIDcol;
    }

    public void setApplicantIDcol(TableColumn applicantIDcol) {
        ApplicantIDcol = applicantIDcol;
    }

    public DatePicker getFromdatepicker() {
        return Fromdatepicker;
    }

    public void setFromdatepicker(DatePicker fromdatepicker) {
        Fromdatepicker = fromdatepicker;
    }

    public DatePicker getTodatepicker() {
        return Todatepicker;
    }

    public void setTodatepicker(DatePicker todatepicker) {
        Todatepicker = todatepicker;
    }

    public TableColumn getMarriageDatecol() {
        return MarriageDatecol;
    }

    public void setMarriageDatecol(TableColumn marriageDatecol) {
        MarriageDatecol = marriageDatecol;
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

    public TableView getResulttableview() {
        return resulttableview;
    }

    public void setResulttableview(TableView resulttableview) {
        this.resulttableview = resulttableview;
    }

    public TableColumn getGroomNamecol() {
        return GroomNamecol;
    }

    public void setGroomNamecol(TableColumn groomNamecol) {
        GroomNamecol = groomNamecol;
    }


    @Override
    public String toString() {
        return "ViewAllApplicationsController{" +
                "ApplicantIDcol=" + ApplicantIDcol +
                ", Fromdatepicker=" + Fromdatepicker +
                ", Todatepicker=" + Todatepicker +
                ", MarriageDatecol=" + MarriageDatecol +
                ", SubmissionDatecol=" + SubmissionDatecol +
                ", BrideNamecol=" + BrideNamecol +
                ", resulttableview=" + resulttableview +
                ", GroomNamecol=" + GroomNamecol +
                '}';
    }
}