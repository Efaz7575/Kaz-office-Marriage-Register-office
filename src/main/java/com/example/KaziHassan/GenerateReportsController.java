package com.example.kazioffice.KaziHassan;

import javafx.event.ActionEvent;
import javafx.scene.control.*;

public class GenerateReportsController
{
    @javafx.fxml.FXML
    private TableView GENERATEREPORTtableview;
    @javafx.fxml.FXML
    private TableColumn<Integer> Rejectedcol;
    @javafx.fxml.FXML
    private DatePicker fromDatePicker;
    @javafx.fxml.FXML
    private TableColumn <Integer>Applicationscol;
    @javafx.fxml.FXML
    private Label exportStatusLabel;
    @javafx.fxml.FXML
    private TableColumn <String>Monthcol;
    @javafx.fxml.FXML
    private DatePicker toDatePicker;
    @javafx.fxml.FXML
    private ComboBox<String> reportTypeCombobox;
    @javafx.fxml.FXML
    private TableColumn<Integer> MarriagesRegisteredcol;
    @javafx.fxml.FXML
    private TableColumn<Integer> Approvedcol;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleGENERATEREPORTbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleEXPORTASEXCELbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleEXPORTASPDFbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleResetbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleBackToHomebutton(ActionEvent actionEvent) {
    }

    public GenerateReportsController(TableView GENERATEREPORTtableview, TableColumn rejectedcol, DatePicker fromDatePicker, TableColumn applicationscol, Label exportStatusLabel, TableColumn monthcol, DatePicker toDatePicker, ComboBox reportTypeCombobox, TableColumn marriagesRegisteredcol, TableColumn approvedcol) {
        this.GENERATEREPORTtableview = GENERATEREPORTtableview;
        Rejectedcol = rejectedcol;
        this.fromDatePicker = fromDatePicker;
        Applicationscol = applicationscol;
        this.exportStatusLabel = exportStatusLabel;
        Monthcol = monthcol;
        this.toDatePicker = toDatePicker;
        this.reportTypeCombobox = reportTypeCombobox;
        MarriagesRegisteredcol = marriagesRegisteredcol;
        Approvedcol = approvedcol;
    }

    public TableView getGENERATEREPORTtableview() {
        return GENERATEREPORTtableview;
    }

    public void setGENERATEREPORTtableview(TableView GENERATEREPORTtableview) {
        this.GENERATEREPORTtableview = GENERATEREPORTtableview;
    }

    public TableColumn getRejectedcol() {
        return Rejectedcol;
    }

    public void setRejectedcol(TableColumn rejectedcol) {
        Rejectedcol = rejectedcol;
    }

    public DatePicker getFromDatePicker() {
        return fromDatePicker;
    }

    public void setFromDatePicker(DatePicker fromDatePicker) {
        this.fromDatePicker = fromDatePicker;
    }

    public TableColumn getApplicationscol() {
        return Applicationscol;
    }

    public void setApplicationscol(TableColumn applicationscol) {
        Applicationscol = applicationscol;
    }

    public Label getExportStatusLabel() {
        return exportStatusLabel;
    }

    public void setExportStatusLabel(Label exportStatusLabel) {
        this.exportStatusLabel = exportStatusLabel;
    }

    public TableColumn getMonthcol() {
        return Monthcol;
    }

    public void setMonthcol(TableColumn monthcol) {
        Monthcol = monthcol;
    }

    public DatePicker getToDatePicker() {
        return toDatePicker;
    }

    public void setToDatePicker(DatePicker toDatePicker) {
        this.toDatePicker = toDatePicker;
    }

    public ComboBox getReportTypeCombobox() {
        return reportTypeCombobox;
    }

    public void setReportTypeCombobox(ComboBox reportTypeCombobox) {
        this.reportTypeCombobox = reportTypeCombobox;
    }

    public TableColumn getMarriagesRegisteredcol() {
        return MarriagesRegisteredcol;
    }

    public void setMarriagesRegisteredcol(TableColumn marriagesRegisteredcol) {
        MarriagesRegisteredcol = marriagesRegisteredcol;
    }

    public TableColumn getApprovedcol() {
        return Approvedcol;
    }

    public void setApprovedcol(TableColumn approvedcol) {
        Approvedcol = approvedcol;
    }


    @Override
    public String toString() {
        return "GenerateReportsController{" +
                "GENERATEREPORTtableview=" + GENERATEREPORTtableview +
                ", Rejectedcol=" + Rejectedcol +
                ", fromDatePicker=" + fromDatePicker +
                ", Applicationscol=" + Applicationscol +
                ", exportStatusLabel=" + exportStatusLabel +
                ", Monthcol=" + Monthcol +
                ", toDatePicker=" + toDatePicker +
                ", reportTypeCombobox=" + reportTypeCombobox +
                ", MarriagesRegisteredcol=" + MarriagesRegisteredcol +
                ", Approvedcol=" + Approvedcol +
                '}';
    }
}