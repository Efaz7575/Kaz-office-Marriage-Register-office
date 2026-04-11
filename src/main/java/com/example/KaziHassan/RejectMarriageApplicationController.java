package com.example.kazioffice.KaziHassan;

import javafx.event.ActionEvent;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;

public class RejectMarriageApplicationController
{
    @javafx.fxml.FXML
    private CheckBox invalidInfoIssuecheckbox;
    @javafx.fxml.FXML
    private TextArea ApplicationDetailstextarea;
    @javafx.fxml.FXML
    private CheckBox ageIssuecheckbox;
    @javafx.fxml.FXML
    private CheckBox missingDocsIssuecheckbox;
    @javafx.fxml.FXML
    private ListView<String> UPLOADEDDOCUMENTSlistview;
    @javafx.fxml.FXML
    private CheckBox witnessIssuecheckbox;
    @javafx.fxml.FXML
    private CheckBox feeIssuecheckbox;
    @javafx.fxml.FXML
    private ListView<String> applicantlistview;
    @javafx.fxml.FXML
    private CheckBox otherIssuecheckbox;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleREJECTAPPLICATIONbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleBackToHomebutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleClearFormbutton(ActionEvent actionEvent) {
    }


    public RejectMarriageApplicationController(CheckBox invalidInfoIssuecheckbox, TextArea applicationDetailstextarea, CheckBox ageIssuecheckbox, CheckBox missingDocsIssuecheckbox, ListView UPLOADEDDOCUMENTSlistview, CheckBox witnessIssuecheckbox, CheckBox feeIssuecheckbox, ListView applicantlistview, CheckBox otherIssuecheckbox) {
        this.invalidInfoIssuecheckbox = invalidInfoIssuecheckbox;
        ApplicationDetailstextarea = applicationDetailstextarea;
        this.ageIssuecheckbox = ageIssuecheckbox;
        this.missingDocsIssuecheckbox = missingDocsIssuecheckbox;
        this.UPLOADEDDOCUMENTSlistview = UPLOADEDDOCUMENTSlistview;
        this.witnessIssuecheckbox = witnessIssuecheckbox;
        this.feeIssuecheckbox = feeIssuecheckbox;
        this.applicantlistview = applicantlistview;
        this.otherIssuecheckbox = otherIssuecheckbox;
    }

    public CheckBox getInvalidInfoIssuecheckbox() {
        return invalidInfoIssuecheckbox;
    }

    public void setInvalidInfoIssuecheckbox(CheckBox invalidInfoIssuecheckbox) {
        this.invalidInfoIssuecheckbox = invalidInfoIssuecheckbox;
    }

    public TextArea getApplicationDetailstextarea() {
        return ApplicationDetailstextarea;
    }

    public void setApplicationDetailstextarea(TextArea applicationDetailstextarea) {
        ApplicationDetailstextarea = applicationDetailstextarea;
    }

    public CheckBox getAgeIssuecheckbox() {
        return ageIssuecheckbox;
    }

    public void setAgeIssuecheckbox(CheckBox ageIssuecheckbox) {
        this.ageIssuecheckbox = ageIssuecheckbox;
    }

    public CheckBox getMissingDocsIssuecheckbox() {
        return missingDocsIssuecheckbox;
    }

    public void setMissingDocsIssuecheckbox(CheckBox missingDocsIssuecheckbox) {
        this.missingDocsIssuecheckbox = missingDocsIssuecheckbox;
    }

    public ListView getUPLOADEDDOCUMENTSlistview() {
        return UPLOADEDDOCUMENTSlistview;
    }

    public void setUPLOADEDDOCUMENTSlistview(ListView UPLOADEDDOCUMENTSlistview) {
        this.UPLOADEDDOCUMENTSlistview = UPLOADEDDOCUMENTSlistview;
    }

    public CheckBox getWitnessIssuecheckbox() {
        return witnessIssuecheckbox;
    }

    public void setWitnessIssuecheckbox(CheckBox witnessIssuecheckbox) {
        this.witnessIssuecheckbox = witnessIssuecheckbox;
    }

    public CheckBox getFeeIssuecheckbox() {
        return feeIssuecheckbox;
    }

    public void setFeeIssuecheckbox(CheckBox feeIssuecheckbox) {
        this.feeIssuecheckbox = feeIssuecheckbox;
    }

    public ListView getApplicantlistview() {
        return applicantlistview;
    }

    public void setApplicantlistview(ListView applicantlistview) {
        this.applicantlistview = applicantlistview;
    }

    public CheckBox getOtherIssuecheckbox() {
        return otherIssuecheckbox;
    }

    public void setOtherIssuecheckbox(CheckBox otherIssuecheckbox) {
        this.otherIssuecheckbox = otherIssuecheckbox;
    }

    @Override
    public String toString() {
        return "RejectMarriageApplicationController{" +
                "invalidInfoIssuecheckbox=" + invalidInfoIssuecheckbox +
                ", ApplicationDetailstextarea=" + ApplicationDetailstextarea +
                ", ageIssuecheckbox=" + ageIssuecheckbox +
                ", missingDocsIssuecheckbox=" + missingDocsIssuecheckbox +
                ", UPLOADEDDOCUMENTSlistview=" + UPLOADEDDOCUMENTSlistview +
                ", witnessIssuecheckbox=" + witnessIssuecheckbox +
                ", feeIssuecheckbox=" + feeIssuecheckbox +
                ", applicantlistview=" + applicantlistview +
                ", otherIssuecheckbox=" + otherIssuecheckbox +
                '}';
    }
}