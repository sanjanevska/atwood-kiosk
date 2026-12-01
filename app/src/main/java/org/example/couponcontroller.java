package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;

public class couponcontroller implements Initializable {

  @FXML
  private Button back;

  @FXML
  private Button redeemcoupon;

  @FXML
  private TextField coupon;

  @FXML
  private Label writeCoupon;

  @FXML
  private Label couponAdded;

  @FXML
  private Label couponLabel;

  private final CouponRepo couponRepo = new CouponRepo();

  @Override
  public void initialize(URL location, ResourceBundle resources) {
    ResourceBundle bundle = LanguageManager.getBundle();
    back.setText(bundle.getString("button.back"));
    redeemcoupon.setText(bundle.getString("button.redeemcoupon"));
    writeCoupon.setText(bundle.getString("label.writeCoupon"));
    couponAdded.setText(bundle.getString("label.couponAdded"));
  }

  @FXML
  private void handleback(ActionEvent event) {
    loadScene("/layout/Checkout.fxml");
  }

  @FXML
  private void couponadmin(ActionEvent event) {
    String code = coupon.getText().trim().toUpperCase();

    if (code.equals("ADMIN")) {
      loadScene("/layout/adminpanelLogin.fxml");
      return;
    }

    CouponModel foundCoupon = couponRepo.findValidCoupon(code);
    if (foundCoupon != null) {
      CartManager.getCurrentCart().applyCoupon(code);
      loadScene("/layout/Checkout.fxml");
    } else {
      showError("Invalid or expired coupon.");
    }
  }

  private void loadScene(String fxmlPath) {
    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath));
      Parent root = loader.load();

      Scene scene = new Scene(root);
      scene.getStylesheets().add(getClass().getResource("/css/checkout.css").toExternalForm());

      Stage stage = (Stage) coupon.getScene().getWindow();
      stage.setScene(scene);
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  private void showError(String message) {
    Alert alert = new Alert(Alert.AlertType.ERROR);
    alert.setTitle("Coupon Error");
    alert.setHeaderText(null);
    alert.setContentText(message);
    alert.showAndWait();
  }
}
