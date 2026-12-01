package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class adminrecommend {

    @FXML
    private void addRecommendedItems(ActionEvent event) {
        loadScene(event, "/layout/AdminAddRecommended.fxml");
    }

    @FXML
    private void removeRecommendedItems(ActionEvent event) {
        loadScene(event, "/layout/AdminRemoveRecommended.fxml");
    }

    @FXML
    private void editRecommendedItems(ActionEvent event) {
        loadScene(event, "/layout/AdminEditRecommended.fxml");
    }

    @FXML
    private void gotomainview(ActionEvent event) {
        loadScene(event, "/layout/mainview.fxml");
    }

    @FXML
    private void gotocheckout(ActionEvent event) {
        loadScene(event, "/layout/Checkout.fxml");
    }

    @FXML
    private void gotofirstview(ActionEvent event) {
        loadScene(event, "/layout/First_view.fxml");
    }

    @FXML
    private void gotoadmin(ActionEvent event) {
    loadScene(event, "/layout/adminpanelMain.fxml");
    }

    private void loadScene(ActionEvent event, String fxmlPath) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
            Parent root = loader.load();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
