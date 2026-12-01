package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminSaleAdd {

  @FXML
  private MenuButton menuButton;

  @FXML
  private ImageView lab;

  @FXML
  private Label FoodItemName;

  @FXML
  private Label CurrentPrice;

  @FXML
  private TextField price;

  private int selectedItemId = -1;

  @FXML
  public void initialize() {
    try (Connection conn = DatabaseConnector.getConnection()) {
      String query = "SELECT id, name FROM FoodItem";
      PreparedStatement stmt = conn.prepareStatement(query);
      ResultSet rs = stmt.executeQuery();

      while (rs.next()) {
        int itemId = rs.getInt("id");
        String itemName = rs.getString("name");

        javafx.scene.control.MenuItem item = new javafx.scene.control.MenuItem(itemName);
        item.setOnAction(e -> selectItem(itemId, itemName));
        menuButton.getItems().add(item);
      }

    } catch (SQLException e) {
      e.printStackTrace();
      showAlert("Error loading items.");
    }
  }

  private void selectItem(int id, String name) {
    selectedItemId = id;
    FoodItemName.setText(name);
    menuButton.setText(name);

    try (Connection conn = DatabaseConnector.getConnection()) {
      String query = "SELECT price, image FROM FoodItem WHERE id = ?";
      PreparedStatement stmt = conn.prepareStatement(query);
      stmt.setInt(1, id);
      ResultSet rs = stmt.executeQuery();

      if (rs.next()) {
        double currentPrice = rs.getDouble("price");
        String imagePath = rs.getString("image");

        CurrentPrice.setText(String.format("Current Price: %.2f", currentPrice));

        if (imagePath != null && !imagePath.isEmpty()) {
          try {
            Image image = new Image(getClass().getResource(imagePath).toExternalForm());
            lab.setImage(image);
            System.out.println("Loaded image from: " + imagePath);
          } catch (Exception e) {
            System.out.println("Failed to load image at: " + imagePath);
            e.printStackTrace();
            lab.setImage(null);
          }
        } else {
          lab.setImage(null);
        }
      }

    } catch (SQLException e) {
      e.printStackTrace();
      showAlert("Error loading item details.");
    }
  }


  @FXML
  public void addingredienttokiosk(ActionEvent event) {
    if (selectedItemId == -1) {
      showAlert("Please select an item.");
      return;
    }

    String salePriceText = price.getText();
    if (salePriceText == null || salePriceText.isEmpty()) {
      showAlert("Please enter a sale price.");
      return;
    }

    try {
      double salePrice = Double.parseDouble(salePriceText);

      try (Connection conn = DatabaseConnector.getConnection()) {
        conn.setAutoCommit(false); 


        String saleQuery = "REPLACE INTO SaleOverrides (item_id, sale_price) VALUES (?, ?)";
        try (PreparedStatement stmt = conn.prepareStatement(saleQuery)) {
          stmt.setInt(1, selectedItemId);
          stmt.setDouble(2, salePrice);
          stmt.executeUpdate();
        }

        int salesCategoryId = 8;

        String insertSaleCategory = "INSERT IGNORE INTO FoodItemCategories (food_item_id, category_id) VALUES (?, ?)";
        try (PreparedStatement insertStmt = conn.prepareStatement(insertSaleCategory)) {
          insertStmt.setInt(1, selectedItemId);
          insertStmt.setInt(2, salesCategoryId);
          insertStmt.executeUpdate();
        }

        conn.commit();

        showAlert("Sale price added successfully.");
        price.clear();
        CurrentPrice.setText("Current Price:");
        FoodItemName.setText("");
        lab.setImage(null);
        selectedItemId = -1;

      } catch (SQLException e) {
        e.printStackTrace();
        showAlert("Error adding sale price to database.");
      }

    } catch (NumberFormatException e) {
      showAlert("Invalid price format. Use a valid number.");
    }
  }

  @FXML
  public void backtoadminpanel(ActionEvent event) {
    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/adminpanelSale.fxml"));
      Parent root = loader.load();
      Scene scene = new Scene(root);
      Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
      stage.setScene(scene);
      stage.show();
    } catch (IOException e) {
      e.printStackTrace();
      showAlert("Unable to load admin panel.");
    }
  }

  private void showAlert(String message) {
    Alert alert = new Alert(Alert.AlertType.INFORMATION);
    alert.setContentText(message);
    alert.showAndWait();
  }
}
