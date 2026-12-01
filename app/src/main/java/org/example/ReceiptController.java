package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class ReceiptController {
    @FXML
    private Button yesButton;

    @FXML
    private Button noButton;

    @FXML
    private Label infoLabel;

    @FXML
    public void initialize() {
        yesButton.setOnAction(e -> handleYesButton());
        noButton.setOnAction(e -> handleNoButton());
    }

    private void handleYesButton() {
        System.out.println("Receipt will be printed completely.");
    }

    private void handleNoButton() {
        System.out.println("Only receipt number will be printed.");
    }
}
