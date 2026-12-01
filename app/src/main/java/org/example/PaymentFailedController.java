package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class PaymentFailedController {
    

    @FXML
    private Label paymentFailedLabel;

    @FXML
    private Button retryButton;

    @FXML
    private Button payAtRegisterButton;

    @FXML
    private Button cancelButton;

    @FXML
    private void initialize() {
        paymentFailedLabel.setText("Your payment has failed!");
    }

    @FXML
    private void onRetryButtonClicked() {
        System.out.println("Retrying payment...");
    }

    @FXML
    private void onPayAtRegisterButtonClicked() {
        System.out.println("Redirecting to manual payment...");
    }

    @FXML
    private void onCancelButtonClicked() {
        System.out.println("Cancelling payment process...");
    }
}