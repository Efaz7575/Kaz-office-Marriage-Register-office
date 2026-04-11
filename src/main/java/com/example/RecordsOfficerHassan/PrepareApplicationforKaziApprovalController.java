package com.example.kazioffice.RecordsOfficerHassan;

import javafx.event.ActionEvent;

public class PrepareApplicationforKaziApprovalController
{
    @javafx.fxml.FXML
    private TextArea verificationSummaryArea;
    @javafx.fxml.FXML
    private CheckBox groomNidCheck;
    @javafx.fxml.FXML
    private CheckBox ageCheck;
    @javafx.fxml.FXML
    private CheckBox brideNidCheck;
    @javafx.fxml.FXML
    private CheckBox groomInfoCheck;
    @javafx.fxml.FXML
    private TextField BrideNamefeild;
    @javafx.fxml.FXML
    private CheckBox witness2Check;
    @javafx.fxml.FXML
    private CheckBox birthCertCheck;
    @javafx.fxml.FXML
    private CheckBox witness1Check;
    @javafx.fxml.FXML
    private CheckBox brideInfoCheck;
    @javafx.fxml.FXML
    private CheckBox photoCheck;
    @javafx.fxml.FXML
    private AnchorPane MarriageDatepicker;
    @javafx.fxml.FXML
    private TextField GroomNamefeild;
    @javafx.fxml.FXML
    private DatePicker marraigeDatePicker;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleRESETbutton(ActionEvent actionEvent) {

    }

    @javafx.fxml.FXML
    public void handleBackToHomebutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleSENDTOKAZIbutton(ActionEvent actionEvent) {

    }


    public PrepareApplicationforKaziApprovalController(TextArea verificationSummaryArea, CheckBox groomNidCheck, CheckBox ageCheck, CheckBox brideNidCheck, CheckBox groomInfoCheck, TextField brideNamefeild, CheckBox witness2Check, CheckBox birthCertCheck, CheckBox witness1Check, CheckBox brideInfoCheck, CheckBox photoCheck, AnchorPane marriageDatepicker, TextField groomNamefeild, DatePicker marraigeDatePicker) {
        this.verificationSummaryArea = verificationSummaryArea;
        this.groomNidCheck = groomNidCheck;
        this.ageCheck = ageCheck;
        this.brideNidCheck = brideNidCheck;
        this.groomInfoCheck = groomInfoCheck;
        BrideNamefeild = brideNamefeild;
        this.witness2Check = witness2Check;
        this.birthCertCheck = birthCertCheck;
        this.witness1Check = witness1Check;
        this.brideInfoCheck = brideInfoCheck;
        this.photoCheck = photoCheck;
        MarriageDatepicker = marriageDatepicker;
        GroomNamefeild = groomNamefeild;
        this.marraigeDatePicker = marraigeDatePicker;
    }

    public TextArea getVerificationSummaryArea() {
        return verificationSummaryArea;
    }

    public void setVerificationSummaryArea(TextArea verificationSummaryArea) {
        this.verificationSummaryArea = verificationSummaryArea;
    }

    public CheckBox getGroomNidCheck() {
        return groomNidCheck;
    }

    public void setGroomNidCheck(CheckBox groomNidCheck) {
        this.groomNidCheck = groomNidCheck;
    }

    public CheckBox getAgeCheck() {
        return ageCheck;
    }

    public void setAgeCheck(CheckBox ageCheck) {
        this.ageCheck = ageCheck;
    }

    public CheckBox getBrideNidCheck() {
        return brideNidCheck;
    }

    public void setBrideNidCheck(CheckBox brideNidCheck) {
        this.brideNidCheck = brideNidCheck;
    }

    public CheckBox getGroomInfoCheck() {
        return groomInfoCheck;
    }

    public void setGroomInfoCheck(CheckBox groomInfoCheck) {
        this.groomInfoCheck = groomInfoCheck;
    }

    public TextField getBrideNamefeild() {
        return BrideNamefeild;
    }

    public void setBrideNamefeild(TextField brideNamefeild) {
        BrideNamefeild = brideNamefeild;
    }

    public CheckBox getWitness2Check() {
        return witness2Check;
    }

    public void setWitness2Check(CheckBox witness2Check) {
        this.witness2Check = witness2Check;
    }

    public CheckBox getBirthCertCheck() {
        return birthCertCheck;
    }

    public void setBirthCertCheck(CheckBox birthCertCheck) {
        this.birthCertCheck = birthCertCheck;
    }

    public CheckBox getWitness1Check() {
        return witness1Check;
    }

    public void setWitness1Check(CheckBox witness1Check) {
        this.witness1Check = witness1Check;
    }

    public CheckBox getBrideInfoCheck() {
        return brideInfoCheck;
    }

    public void setBrideInfoCheck(CheckBox brideInfoCheck) {
        this.brideInfoCheck = brideInfoCheck;
    }

    public CheckBox getPhotoCheck() {
        return photoCheck;
    }

    public void setPhotoCheck(CheckBox photoCheck) {
        this.photoCheck = photoCheck;
    }

    public AnchorPane getMarriageDatepicker() {
        return MarriageDatepicker;
    }

    public void setMarriageDatepicker(AnchorPane marriageDatepicker) {
        MarriageDatepicker = marriageDatepicker;
    }

    public TextField getGroomNamefeild() {
        return GroomNamefeild;
    }

    public void setGroomNamefeild(TextField groomNamefeild) {
        GroomNamefeild = groomNamefeild;
    }

    public DatePicker getMarraigeDatePicker() {
        return marraigeDatePicker;
    }

    public void setMarraigeDatePicker(DatePicker marraigeDatePicker) {
        this.marraigeDatePicker = marraigeDatePicker;
    }


    @Override
    public String toString() {
        return "PrepareApplicationforKaziApprovalController{" +
                "verificationSummaryArea=" + verificationSummaryArea +
                ", groomNidCheck=" + groomNidCheck +
                ", ageCheck=" + ageCheck +
                ", brideNidCheck=" + brideNidCheck +
                ", groomInfoCheck=" + groomInfoCheck +
                ", BrideNamefeild=" + BrideNamefeild +
                ", witness2Check=" + witness2Check +
                ", birthCertCheck=" + birthCertCheck +
                ", witness1Check=" + witness1Check +
                ", brideInfoCheck=" + brideInfoCheck +
                ", photoCheck=" + photoCheck +
                ", MarriageDatepicker=" + MarriageDatepicker +
                ", GroomNamefeild=" + GroomNamefeild +
                ", marraigeDatePicker=" + marraigeDatePicker +
                '}';
    }
}