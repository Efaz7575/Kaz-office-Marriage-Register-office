package com.example._3134;

import javafx.event.ActionEvent;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;

public class DashboardController
{
    @javafx.fxml.FXML
    public void initialize() {
    }

    private void switchScene(ActionEvent event, String fxmlFileName) throws IOException {
        Parent root = FXMLLoader.load(getClass().getResource(fxmlFileName));
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @javafx.fxml.FXML
    public void SearchMarriageRecordButtonOA(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "SearchRecord.fxml");
    }

    @javafx.fxml.FXML
    public void UpdateProfileButtonOA(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "UpdateProfile.fxml");
    }

    @javafx.fxml.FXML
    public void LogoutDashboardButtonOA(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "hello-view.fxml");
    }

    @javafx.fxml.FXML
    public void VerifyCertificateButtonOA(ActionEvent actionEvent) throws IOException {
        switchScene(actionEvent, "CertificateDetails.fxml");
    }
}