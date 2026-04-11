package com.example.kazioffice.RecordsOfficerHassan;

public class VerifyDocumentUploadsController
{
    @javafx.fxml.FXML
    private ListView listofapplicant;
    @javafx.fxml.FXML
    private TextArea notificationMessageArea;
    @javafx.fxml.FXML
    private CheckBox GroomNIDcheckbox;
    @javafx.fxml.FXML
    private CheckBox BrideNIDcheckbox;
    @javafx.fxml.FXML
    private CheckBox Photographscheckbox;
    @javafx.fxml.FXML
    private Label notificationStatusLabel;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleViewDocumentofBrideNIDbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleRESETbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleMARKASVERIFIEDbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleViewDocumentofGroomNIDbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleViewDocumentofweddingpicturesbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleBackToHomebutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleSENDNOTIFICATIONbutton(ActionEvent actionEvent) {
    }

    public VerifyDocumentUploadsController(ListView listofapplicant, TextArea notificationMessageArea, CheckBox groomNIDcheckbox, CheckBox brideNIDcheckbox, CheckBox photographscheckbox, Label notificationStatusLabel) {
        this.listofapplicant = listofapplicant;
        this.notificationMessageArea = notificationMessageArea;
        GroomNIDcheckbox = groomNIDcheckbox;
        BrideNIDcheckbox = brideNIDcheckbox;
        Photographscheckbox = photographscheckbox;
        this.notificationStatusLabel = notificationStatusLabel;
    }

    public ListView getListofapplicant() {
        return listofapplicant;
    }

    public void setListofapplicant(ListView listofapplicant) {
        this.listofapplicant = listofapplicant;
    }

    public TextArea getNotificationMessageArea() {
        return notificationMessageArea;
    }

    public void setNotificationMessageArea(TextArea notificationMessageArea) {
        this.notificationMessageArea = notificationMessageArea;
    }

    public CheckBox getGroomNIDcheckbox() {
        return GroomNIDcheckbox;
    }

    public void setGroomNIDcheckbox(CheckBox groomNIDcheckbox) {
        GroomNIDcheckbox = groomNIDcheckbox;
    }

    public CheckBox getBrideNIDcheckbox() {
        return BrideNIDcheckbox;
    }

    public void setBrideNIDcheckbox(CheckBox brideNIDcheckbox) {
        BrideNIDcheckbox = brideNIDcheckbox;
    }

    public CheckBox getPhotographscheckbox() {
        return Photographscheckbox;
    }

    public void setPhotographscheckbox(CheckBox photographscheckbox) {
        Photographscheckbox = photographscheckbox;
    }

    public Label getNotificationStatusLabel() {
        return notificationStatusLabel;
    }

    public void setNotificationStatusLabel(Label notificationStatusLabel) {
        this.notificationStatusLabel = notificationStatusLabel;
    }


    @Override
    public String toString() {
        return "VerifyDocumentUploadsController{" +
                "listofapplicant=" + listofapplicant +
                ", notificationMessageArea=" + notificationMessageArea +
                ", GroomNIDcheckbox=" + GroomNIDcheckbox +
                ", BrideNIDcheckbox=" + BrideNIDcheckbox +
                ", Photographscheckbox=" + Photographscheckbox +
                ", notificationStatusLabel=" + notificationStatusLabel +
                '}';
    }
}