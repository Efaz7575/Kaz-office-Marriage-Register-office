package com.example.kazioffice.RecordsOfficerHassan;

public class ManagePersonalProfileController
{
    @javafx.fxml.FXML
    private TextField EmailAddresstextfeild;
    @javafx.fxml.FXML
    private TextField nametextfeild;
    @javafx.fxml.FXML
    private TextField PhoneNumbertextfeild;
    @javafx.fxml.FXML
    private TextField NewPasswordtextfeild;
    @javafx.fxml.FXML
    private TextField EmployeeIDtextfeild;
    @javafx.fxml.FXML
    private TextField ConfirmNewPasswordtextfeild;
    @javafx.fxml.FXML
    private TextField CurrentPasswordtextfeild;

    @javafx.fxml.FXML
    public void initialize() {
    }

    @javafx.fxml.FXML
    public void handleLOGOUTbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleUPDATEPROFILEbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleCLEARbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleRESETbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleCHANGEPASSWORDbutton(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleBackToHomebutton(ActionEvent actionEvent) {
    }

    public ManagePersonalProfileController(TextField emailAddresstextfeild, TextField nametextfeild, TextField phoneNumbertextfeild, TextField newPasswordtextfeild, TextField employeeIDtextfeild, TextField confirmNewPasswordtextfeild, TextField currentPasswordtextfeild) {
        EmailAddresstextfeild = emailAddresstextfeild;
        this.nametextfeild = nametextfeild;
        PhoneNumbertextfeild = phoneNumbertextfeild;
        NewPasswordtextfeild = newPasswordtextfeild;
        EmployeeIDtextfeild = employeeIDtextfeild;
        ConfirmNewPasswordtextfeild = confirmNewPasswordtextfeild;
        CurrentPasswordtextfeild = currentPasswordtextfeild;
    }

    public TextField getEmailAddresstextfeild() {
        return EmailAddresstextfeild;
    }

    public void setEmailAddresstextfeild(TextField emailAddresstextfeild) {
        EmailAddresstextfeild = emailAddresstextfeild;
    }

    public TextField getNametextfeild() {
        return nametextfeild;
    }

    public void setNametextfeild(TextField nametextfeild) {
        this.nametextfeild = nametextfeild;
    }

    public TextField getPhoneNumbertextfeild() {
        return PhoneNumbertextfeild;
    }

    public void setPhoneNumbertextfeild(TextField phoneNumbertextfeild) {
        PhoneNumbertextfeild = phoneNumbertextfeild;
    }

    public TextField getNewPasswordtextfeild() {
        return NewPasswordtextfeild;
    }

    public void setNewPasswordtextfeild(TextField newPasswordtextfeild) {
        NewPasswordtextfeild = newPasswordtextfeild;
    }

    public TextField getEmployeeIDtextfeild() {
        return EmployeeIDtextfeild;
    }

    public void setEmployeeIDtextfeild(TextField employeeIDtextfeild) {
        EmployeeIDtextfeild = employeeIDtextfeild;
    }

    public TextField getConfirmNewPasswordtextfeild() {
        return ConfirmNewPasswordtextfeild;
    }

    public void setConfirmNewPasswordtextfeild(TextField confirmNewPasswordtextfeild) {
        ConfirmNewPasswordtextfeild = confirmNewPasswordtextfeild;
    }

    public TextField getCurrentPasswordtextfeild() {
        return CurrentPasswordtextfeild;
    }

    public void setCurrentPasswordtextfeild(TextField currentPasswordtextfeild) {
        CurrentPasswordtextfeild = currentPasswordtextfeild;
    }

    @Override
    public String toString() {
        return "ManagePersonalProfileController{" +
                "EmailAddresstextfeild=" + EmailAddresstextfeild +
                ", nametextfeild=" + nametextfeild +
                ", PhoneNumbertextfeild=" + PhoneNumbertextfeild +
                ", NewPasswordtextfeild=" + NewPasswordtextfeild +
                ", EmployeeIDtextfeild=" + EmployeeIDtextfeild +
                ", ConfirmNewPasswordtextfeild=" + ConfirmNewPasswordtextfeild +
                ", CurrentPasswordtextfeild=" + CurrentPasswordtextfeild +
                '}';
    }
}