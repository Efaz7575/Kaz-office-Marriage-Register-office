package com.example.kazioffice.KaziHassan;

import javafx.event.ActionEvent;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class SearchMarriageRecordsController
{
    @javafx.fxml.FXML
    private TextField brideorgroomnamefield;
    @javafx.fxml.FXML
    private DatePicker marriagedatepicker;
    @javafx.fxml.FXML
    private TableColumn<Integer> ApplicantIDcol;
    @javafx.fxml.FXML
    private TableColumn<String> KaziSignaturecol;
    @javafx.fxml.FXML
    private TextField RegistrationNumberfeild;
    @javafx.fxml.FXML
    private TableColumn<String> BrideNamecol;
    @javafx.fxml.FXML
    private TableColumn<String> MarraigeDatecol;
    @javafx.fxml.FXML
    private TableView  SearchResultstableview;
    @javafx.fxml.FXML
    private TableColumn <String> Witnessdetailscol;
    @javafx.fxml.FXML
    private TableColumn<String> GroomNamecol;

    @javafx.fxml.FXML
    public void initialize() {
    }


    public SearchMarriageRecordsController() {
    }

    @javafx.fxml.FXML
    public void handleCLEARbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleRESETbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleSEARCHbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleBackToHomebutton(ActionEvent actionEvent) {
    }

    public SearchMarriageRecordsController(TextField brideorgroomnamefield, DatePicker marriagedatepicker, TableColumn applicantIDcol, TableColumn kaziSignaturecol, TextField registrationNumberfeild, TableColumn brideNamecol, TableColumn marraigeDatecol, TableView searchResultstableview, TableColumn witnessdetailscol, TableColumn groomNamecol) {
        this.brideorgroomnamefield = brideorgroomnamefield;
        this.marriagedatepicker = marriagedatepicker;
        ApplicantIDcol = applicantIDcol;
        KaziSignaturecol = kaziSignaturecol;
        RegistrationNumberfeild = registrationNumberfeild;
        BrideNamecol = brideNamecol;
        MarraigeDatecol = marraigeDatecol;
        SearchResultstableview = searchResultstableview;
        Witnessdetailscol = witnessdetailscol;
        GroomNamecol = groomNamecol;
    }

    public TextField getBrideorgroomnamefield() {
        return brideorgroomnamefield;
    }

    public void setBrideorgroomnamefield(TextField brideorgroomnamefield) {
        this.brideorgroomnamefield = brideorgroomnamefield;
    }

    public DatePicker getMarriagedatepicker() {
        return marriagedatepicker;
    }

    public void setMarriagedatepicker(DatePicker marriagedatepicker) {
        this.marriagedatepicker = marriagedatepicker;
    }

    public TableColumn getApplicantIDcol() {
        return ApplicantIDcol;
    }

    public void setApplicantIDcol(TableColumn applicantIDcol) {
        ApplicantIDcol = applicantIDcol;
    }

    public TableColumn getKaziSignaturecol() {
        return KaziSignaturecol;
    }

    public void setKaziSignaturecol(TableColumn kaziSignaturecol) {
        KaziSignaturecol = kaziSignaturecol;
    }

    public TextField getRegistrationNumberfeild() {
        return RegistrationNumberfeild;
    }

    public void setRegistrationNumberfeild(TextField registrationNumberfeild) {
        RegistrationNumberfeild = registrationNumberfeild;
    }

    public TableColumn getBrideNamecol() {
        return BrideNamecol;
    }

    public void setBrideNamecol(TableColumn brideNamecol) {
        BrideNamecol = brideNamecol;
    }

    public TableColumn getMarraigeDatecol() {
        return MarraigeDatecol;
    }

    public void setMarraigeDatecol(TableColumn marraigeDatecol) {
        MarraigeDatecol = marraigeDatecol;
    }

    public TableView getSearchResultstableview() {
        return SearchResultstableview;
    }

    public void setSearchResultstableview(TableView searchResultstableview) {
        SearchResultstableview = searchResultstableview;
    }

    public TableColumn getWitnessdetailscol() {
        return Witnessdetailscol;
    }

    public void setWitnessdetailscol(TableColumn witnessdetailscol) {
        Witnessdetailscol = witnessdetailscol;
    }

    public TableColumn getGroomNamecol() {
        return GroomNamecol;
    }

    public void setGroomNamecol(TableColumn groomNamecol) {
        GroomNamecol = groomNamecol;
    }


    @Override
    public String toString() {
        return "SearchMarriageRecordsController{" +
                "brideorgroomnamefield=" + brideorgroomnamefield +
                ", marriagedatepicker=" + marriagedatepicker +
                ", ApplicantIDcol=" + ApplicantIDcol +
                ", KaziSignaturecol=" + KaziSignaturecol +
                ", RegistrationNumberfeild=" + RegistrationNumberfeild +
                ", BrideNamecol=" + BrideNamecol +
                ", MarraigeDatecol=" + MarraigeDatecol +
                ", SearchResultstableview=" + SearchResultstableview +
                ", Witnessdetailscol=" + Witnessdetailscol +
                ", GroomNamecol=" + GroomNamecol +
                '}';
    }
}