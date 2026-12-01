package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class AdminMainController {

    @FXML
    private void AccessFoodItems(ActionEvent event) {
        loadScene(event, "/layout/adminpanelFood.fxml");
    }

    @FXML
    private void AccessOnSale(ActionEvent event) {
        loadScene(event, "/layout/adminpanelSale.fxml");
    }

    @FXML
    private void adminlogout(ActionEvent event) {
        AdminSession.setLoggedIn(false);
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/First_view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setTitle("Atwood Kiosk");
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    private void AccessIngredients(ActionEvent event) {
        loadScene(event, "/layout/adminpanelIngredient.fxml");
    }

    @FXML
    private void AccessMeal(ActionEvent event) {
        loadScene(event, "/layout/adminpanelMeal.fxml");
    }

    @FXML
    private void gotomainview(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/mainview.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/css/mainview.css").toExternalForm());
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void AccessRecommended(ActionEvent event) {
        loadScene(event, "/layout/adminpanelRecommend.fxml");
    }

    @FXML
    private void AccessCoupons(ActionEvent event) {
        loadScene(event, "/layout/mainview.fxml");
    }

    @FXML
    private void gotocheckout(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/Checkout.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            scene.getStylesheets().add(getClass().getResource("/css/checkout.css").toExternalForm());
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    @FXML
    private void gotofirstview(ActionEvent event) {
        loadScene(event, "/layout/First_view.fxml");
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
