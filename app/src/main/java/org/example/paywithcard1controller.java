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

public class paywithcard1controller implements Initializable {

    @FXML private Label insertCard;
    @FXML private Button cardInserted;
    @FXML private Button backButton;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ResourceBundle bundle = LanguageManager.getBundle();
        insertCard.setText(bundle.getString("label.insertCard"));
        cardInserted.setText(bundle.getString("button.cardInserted"));
    }

    @FXML
    private void handleBackButton(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/layout/payByOptions.fxml"));
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleInsertingCart(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/layout/paywithcard2.fxml"));
            Stage stage = (Stage) ((javafx.scene.Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
