package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.net.URL;
import java.util.ResourceBundle;
import java.io.IOException;

public class orderCompletedCardController implements Initializable {

    @FXML private Label EstimatedWait;
    @FXML private Button startNewOrder;
    @FXML private Label orderNumber;
    @FXML private Label labelOrderNumber;
    @FXML private Label foodBeWithYou;
    @FXML private Label soonerThanLater;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ResourceBundle bundle = LanguageManager.getBundle();
        startNewOrder.setText(bundle.getString("button.startNewOrder"));
        labelOrderNumber.setText(bundle.getString("label.orderNumber"));
        orderNumber.setText(bundle.getString("label.orderNumber"));
        foodBeWithYou.setText(bundle.getString("label.foodBeWithYou"));
        soonerThanLater.setText(bundle.getString("label.soonerThanLater"));

        orderNumber.setText(String.valueOf(CartManager.getCurrentOrderId()));
    }

    @FXML
    private void handleStartNewOrder(ActionEvent event) throws IOException {
        CartManager.newCart();
        switchScene(event, "/layout/First_view.fxml");
    }

    private void switchScene(ActionEvent event, String fxmlPath) throws IOException {
        ResourceBundle bundle = LanguageManager.getBundle();
        FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath), bundle);
        Parent root = loader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}