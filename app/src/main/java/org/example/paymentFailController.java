package org.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.scene.Node;

public class paymentFailController implements Initializable {

    @FXML
    private Button retry;

    @FXML
    private Button payatregister;

    @FXML
    private Button Cancel;

    @FXML
    private Label paymentFailed;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ResourceBundle bundle = LanguageManager.getBundle();
        retry.setText(bundle.getString("button.retry"));
        payatregister.setText(bundle.getString("button.payatregister"));
        Cancel.setText(bundle.getString("button.Cancel"));
        paymentFailed.setText(bundle.getString("label.paymentFailed"));

    }

    @FXML
    private void handleRetryPayment(ActionEvent event) {
        loadScene(event, "/layout/paywithcard1.fxml");
    }

    @FXML
    private void handlePayAtRegister(ActionEvent event) {
        loadScene(event, "/layout/ordernumber_register.fxml");
    }

    @FXML
    private void handleCancelOrder(ActionEvent event) {
        loadScene(event, "/layout/First_view.fxml");
    }

    private void loadScene(ActionEvent event, String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}