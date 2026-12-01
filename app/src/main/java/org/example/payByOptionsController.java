package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class payByOptionsController implements Initializable {

    @FXML
    private Button payByCard;

    @FXML
    private Button payAtRegister;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ResourceBundle bundle = LanguageManager.getBundle();
        payByCard.setText(bundle.getString("button.payByCard"));
        payAtRegister.setText(bundle.getString("button.payAtRegister"));
    }

    @FXML
    private void handleBackButton(ActionEvent event) {
        switchScene(event, "/layout/checkout.fxml");
    }

    @FXML
    private void PayByCard(ActionEvent event) {
        switchScene(event, "/layout/paywithcard1.fxml");
    }

    @FXML
    private void PayAtRegister(ActionEvent event) {
        switchScene(event, "/layout/ordernumber_register.fxml");
    }

    private void switchScene(ActionEvent event, String fxmlPath) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


