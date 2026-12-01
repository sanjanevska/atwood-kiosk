package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class CardOrderController {

    @FXML
    private Label orderNumberLabel;

    @FXML
    private Label waitTimeLabel;

    @FXML
    private Button startNewOrderButton;

    @FXML
    private Label estimatedTextLabel;

    @FXML
    private Label minutesLabel;

    @FXML
    private void initialize() {
        
    }

    public void setOrderNumber(String orderNumber) {
        orderNumberLabel.setText("# " + orderNumber);
    }

    public void setWaitTime(int minutes) {
        waitTimeLabel.setText(String.valueOf(minutes));
    }

    @FXML
    private void handleStartNewOrder() {
        System.out.println("Starting for new order...");
    }
}

