package com.example.kazioffice.KaziHassan;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class LogoutController
{
    @javafx.fxml.FXML
    private Button handleLOGOUTbutton;
    @javafx.fxml.FXML
    private Button handleCANCELbutton;
    @javafx.fxml.FXML
    private Label logoutStatusLabel;
    @javafx.fxml.FXML
    private Button handleBackToHomebutton;

    @javafx.fxml.FXML
    public void initialize() {
    }

    public LogoutController(Button handleLOGOUTbutton, Button handleCANCELbutton, Label logoutStatusLabel, Button handleBackToHomebutton) {
        this.handleLOGOUTbutton = handleLOGOUTbutton;
        this.handleCANCELbutton = handleCANCELbutton;
        this.logoutStatusLabel = logoutStatusLabel;
        this.handleBackToHomebutton = handleBackToHomebutton;
    }

    public Button getHandleLOGOUTbutton() {
        return handleLOGOUTbutton;
    }

    public void setHandleLOGOUTbutton(Button handleLOGOUTbutton) {
        this.handleLOGOUTbutton = handleLOGOUTbutton;
    }

    public Button getHandleCANCELbutton() {
        return handleCANCELbutton;
    }

    public void setHandleCANCELbutton(Button handleCANCELbutton) {
        this.handleCANCELbutton = handleCANCELbutton;
    }

    public Label getLogoutStatusLabel() {
        return logoutStatusLabel;
    }

    public void setLogoutStatusLabel(Label logoutStatusLabel) {
        this.logoutStatusLabel = logoutStatusLabel;
    }

    public Button getHandleBackToHomebutton() {
        return handleBackToHomebutton;
    }

    public void setHandleBackToHomebutton(Button handleBackToHomebutton) {
        this.handleBackToHomebutton = handleBackToHomebutton;
    }

    @Override
    public String toString() {
        return "LogoutController{" +
                "handleLOGOUTbutton=" + handleLOGOUTbutton +
                ", handleCANCELbutton=" + handleCANCELbutton +
                ", logoutStatusLabel=" + logoutStatusLabel +
                ", handleBackToHomebutton=" + handleBackToHomebutton +
                '}';
    }

    @javafx.fxml.FXML
    public void handlelogoutButton(ActionEvent actionEvent) {

    }

}