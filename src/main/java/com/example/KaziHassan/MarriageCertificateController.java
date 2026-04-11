package com.example.kazioffice.KaziHassan;

import javafx.scene.control.DatePicker;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class MarriageCertificateController
{
    @javafx.fxml.FXML
    private TextField Witness2IDtextfeild;
    @javafx.fxml.FXML
    private TextField OfficerNametextfeild;
    @javafx.fxml.FXML
    private TextField groomMotherNmaefeild;
    @javafx.fxml.FXML
    private DatePicker marraigedatepicker;
    @javafx.fxml.FXML
    private TextField BrideAgefeild;
    @javafx.fxml.FXML
    private TextField groomAgefeild;
    @javafx.fxml.FXML
    private TextField OfficerDigitalSignaturetextfeild;
    @javafx.fxml.FXML
    private TextField Witness1IDtextfeild;
    @javafx.fxml.FXML
    private TextField groomFullNmaefeild;
    @javafx.fxml.FXML
    private TextField BrideAddressfeild;
    @javafx.fxml.FXML
    private TextField BrideFullNmaefeild;
    @javafx.fxml.FXML
    private TextField BrideMotherNmaefeild;
    @javafx.fxml.FXML
    private TextField Witness2Nametextfeild;
    @javafx.fxml.FXML
    private TextArea GeneratePreviewtextarea;
    @javafx.fxml.FXML
    private TextField BrideFatherNmaefeild;
    @javafx.fxml.FXML
    private TextField Witness1Nametextfeild;
    @javafx.fxml.FXML
    private TextField groomAddressfeild;
    @javafx.fxml.FXML
    private TextField groomFatherNmaefeild;
    @javafx.fxml.FXML
    private TextField RegistrationNumberfeild;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleGeneratePreviewbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleBackToHomebutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleSIGNANDFINALIZEbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleClearFrombutton(ActionEvent actionEvent) {
    }

    public MarriageCertificateController(TextField witness2IDtextfeild, TextField officerNametextfeild, TextField groomMotherNmaefeild, DatePicker marraigedatepicker, TextField brideAgefeild, TextField groomAgefeild, TextField officerDigitalSignaturetextfeild, TextField witness1IDtextfeild, TextField groomFullNmaefeild, TextField brideAddressfeild, TextField brideFullNmaefeild, TextField brideMotherNmaefeild, TextField witness2Nametextfeild, TextArea generatePreviewtextarea, TextField brideFatherNmaefeild) {
        Witness2IDtextfeild = witness2IDtextfeild;
        OfficerNametextfeild = officerNametextfeild;
        this.groomMotherNmaefeild = groomMotherNmaefeild;
        this.marraigedatepicker = marraigedatepicker;
        BrideAgefeild = brideAgefeild;
        this.groomAgefeild = groomAgefeild;
        OfficerDigitalSignaturetextfeild = officerDigitalSignaturetextfeild;
        Witness1IDtextfeild = witness1IDtextfeild;
        this.groomFullNmaefeild = groomFullNmaefeild;
        BrideAddressfeild = brideAddressfeild;
        BrideFullNmaefeild = brideFullNmaefeild;
        BrideMotherNmaefeild = brideMotherNmaefeild;
        Witness2Nametextfeild = witness2Nametextfeild;
        GeneratePreviewtextarea = generatePreviewtextarea;
        BrideFatherNmaefeild = brideFatherNmaefeild;
    }

    public TextField getWitness2IDtextfeild() {
        return Witness2IDtextfeild;
    }

    public void setWitness2IDtextfeild(TextField witness2IDtextfeild) {
        Witness2IDtextfeild = witness2IDtextfeild;
    }

    public TextField getOfficerNametextfeild() {
        return OfficerNametextfeild;
    }

    public void setOfficerNametextfeild(TextField officerNametextfeild) {
        OfficerNametextfeild = officerNametextfeild;
    }

    public TextField getGroomMotherNmaefeild() {
        return groomMotherNmaefeild;
    }

    public void setGroomMotherNmaefeild(TextField groomMotherNmaefeild) {
        this.groomMotherNmaefeild = groomMotherNmaefeild;
    }

    public DatePicker getMarraigedatepicker() {
        return marraigedatepicker;
    }

    public void setMarraigedatepicker(DatePicker marraigedatepicker) {
        this.marraigedatepicker = marraigedatepicker;
    }

    public TextField getBrideAgefeild() {
        return BrideAgefeild;
    }

    public void setBrideAgefeild(TextField brideAgefeild) {
        BrideAgefeild = brideAgefeild;
    }

    public TextField getGroomAgefeild() {
        return groomAgefeild;
    }

    public void setGroomAgefeild(TextField groomAgefeild) {
        this.groomAgefeild = groomAgefeild;
    }

    public TextField getOfficerDigitalSignaturetextfeild() {
        return OfficerDigitalSignaturetextfeild;
    }

    public void setOfficerDigitalSignaturetextfeild(TextField officerDigitalSignaturetextfeild) {
        OfficerDigitalSignaturetextfeild = officerDigitalSignaturetextfeild;
    }

    public TextField getWitness1IDtextfeild() {
        return Witness1IDtextfeild;
    }

    public void setWitness1IDtextfeild(TextField witness1IDtextfeild) {
        Witness1IDtextfeild = witness1IDtextfeild;
    }

    public TextField getGroomFullNmaefeild() {
        return groomFullNmaefeild;
    }

    public void setGroomFullNmaefeild(TextField groomFullNmaefeild) {
        this.groomFullNmaefeild = groomFullNmaefeild;
    }

    public TextField getBrideAddressfeild() {
        return BrideAddressfeild;
    }

    public void setBrideAddressfeild(TextField brideAddressfeild) {
        BrideAddressfeild = brideAddressfeild;
    }

    public TextField getBrideFullNmaefeild() {
        return BrideFullNmaefeild;
    }

    public void setBrideFullNmaefeild(TextField brideFullNmaefeild) {
        BrideFullNmaefeild = brideFullNmaefeild;
    }

    public TextField getBrideMotherNmaefeild() {
        return BrideMotherNmaefeild;
    }

    public void setBrideMotherNmaefeild(TextField brideMotherNmaefeild) {
        BrideMotherNmaefeild = brideMotherNmaefeild;
    }

    public TextField getWitness2Nametextfeild() {
        return Witness2Nametextfeild;
    }

    public void setWitness2Nametextfeild(TextField witness2Nametextfeild) {
        Witness2Nametextfeild = witness2Nametextfeild;
    }

    public TextArea getGeneratePreviewtextarea() {
        return GeneratePreviewtextarea;
    }

    public void setGeneratePreviewtextarea(TextArea generatePreviewtextarea) {
        GeneratePreviewtextarea = generatePreviewtextarea;
    }

    public TextField getBrideFatherNmaefeild() {
        return BrideFatherNmaefeild;
    }

    public void setBrideFatherNmaefeild(TextField brideFatherNmaefeild) {
        BrideFatherNmaefeild = brideFatherNmaefeild;
    }

    public TextField getWitness1Nametextfeild() {
        return Witness1Nametextfeild;
    }

    public void setWitness1Nametextfeild(TextField witness1Nametextfeild) {
        Witness1Nametextfeild = witness1Nametextfeild;
    }

    public TextField getGroomAddressfeild() {
        return groomAddressfeild;
    }

    public void setGroomAddressfeild(TextField groomAddressfeild) {
        this.groomAddressfeild = groomAddressfeild;
    }

    public TextField getGroomFatherNmaefeild() {
        return groomFatherNmaefeild;
    }

    public void setGroomFatherNmaefeild(TextField groomFatherNmaefeild) {
        this.groomFatherNmaefeild = groomFatherNmaefeild;
    }

    public TextField getRegistrationNumberfeild() {
        return RegistrationNumberfeild;
    }

    public void setRegistrationNumberfeild(TextField registrationNumberfeild) {
        RegistrationNumberfeild = registrationNumberfeild;
    }

    public MarriageCertificateController(TextField witness2IDtextfeild, TextField officerNametextfeild, TextField groomMotherNmaefeild, DatePicker marraigedatepicker, TextField brideAgefeild, TextField groomAgefeild, TextField officerDigitalSignaturetextfeild, TextField witness1IDtextfeild, TextField groomFullNmaefeild, TextField brideAddressfeild, TextField brideFullNmaefeild, TextField brideMotherNmaefeild, TextField witness2Nametextfeild, TextArea generatePreviewtextarea, TextField brideFatherNmaefeild, TextField witness1Nametextfeild, TextField groomAddressfeild, TextField groomFatherNmaefeild, TextField registrationNumberfeild) {
        Witness2IDtextfeild = witness2IDtextfeild;
        OfficerNametextfeild = officerNametextfeild;
        this.groomMotherNmaefeild = groomMotherNmaefeild;
        this.marraigedatepicker = marraigedatepicker;
        BrideAgefeild = brideAgefeild;
        this.groomAgefeild = groomAgefeild;
        OfficerDigitalSignaturetextfeild = officerDigitalSignaturetextfeild;
        Witness1IDtextfeild = witness1IDtextfeild;
        this.groomFullNmaefeild = groomFullNmaefeild;
        BrideAddressfeild = brideAddressfeild;
        BrideFullNmaefeild = brideFullNmaefeild;
        BrideMotherNmaefeild = brideMotherNmaefeild;
        Witness2Nametextfeild = witness2Nametextfeild;
        GeneratePreviewtextarea = generatePreviewtextarea;
        BrideFatherNmaefeild = brideFatherNmaefeild;
        Witness1Nametextfeild = witness1Nametextfeild;
        this.groomAddressfeild = groomAddressfeild;
        this.groomFatherNmaefeild = groomFatherNmaefeild;
        RegistrationNumberfeild = registrationNumberfeild;
    }

    @Override
    public String toString() {
        return "MarriageCertificateController{" +
                "Witness2IDtextfeild=" + Witness2IDtextfeild +
                ", OfficerNametextfeild=" + OfficerNametextfeild +
                ", groomMotherNmaefeild=" + groomMotherNmaefeild +
                ", marraigedatepicker=" + marraigedatepicker +
                ", BrideAgefeild=" + BrideAgefeild +
                ", groomAgefeild=" + groomAgefeild +
                ", OfficerDigitalSignaturetextfeild=" + OfficerDigitalSignaturetextfeild +
                ", Witness1IDtextfeild=" + Witness1IDtextfeild +
                ", groomFullNmaefeild=" + groomFullNmaefeild +
                ", BrideAddressfeild=" + BrideAddressfeild +
                ", BrideFullNmaefeild=" + BrideFullNmaefeild +
                ", BrideMotherNmaefeild=" + BrideMotherNmaefeild +
                ", Witness2Nametextfeild=" + Witness2Nametextfeild +
                ", GeneratePreviewtextarea=" + GeneratePreviewtextarea +
                ", BrideFatherNmaefeild=" + BrideFatherNmaefeild +
                ", Witness1Nametextfeild=" + Witness1Nametextfeild +
                ", groomAddressfeild=" + groomAddressfeild +
                ", groomFatherNmaefeild=" + groomFatherNmaefeild +
                ", RegistrationNumberfeild=" + RegistrationNumberfeild +
                '}';
    }
}