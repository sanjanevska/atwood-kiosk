package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.*;

public class AdminSaleEdit {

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
      String query = """
        SELECT fi.id, fi.name
        FROM FoodItem fi
        JOIN FoodItemCategories fic ON fi.id = fic.food_item_id
        WHERE fic.category_id = 8
      """;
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
      showAlert("Error loading items on sale.");
    }
  }


  private void selectItem(int id, String name) { 
    selectedItemId = id;
    FoodItemName.setText(name);
    menuButton.setText(name);

    try (Connection conn = DatabaseConnector.getConnection()) {
      String query = """
        SELECT fi.id, fi.name, fi.price, fi.image
        FROM FoodItem fi
        WHERE fi.id = ?
      """;
      PreparedStatement stmt = conn.prepareStatement(query);
      stmt.setInt(1, id);
      ResultSet rs = stmt.executeQuery();

      if (rs.next()) {
        double currentPrice = rs.getDouble("price");
        String imagePath = rs.getString("image");

        CurrentPrice.setText(String.format("Original Price: %.2f", currentPrice));

        if (imagePath != null && !imagePath.isEmpty()) {
          try {
            Image image = new Image(getClass().getResource(imagePath).toExternalForm());
            lab.setImage(image);
          } catch (Exception e) {
            lab.setImage(null);
            System.out.println("Failed to load image: " + imagePath);
          }
        } else {
          lab.setImage(null);
        }
      }

      String saleQuery = "SELECT sale_price FROM SaleOverrides WHERE item_id = ?";
      PreparedStatement saleStmt = conn.prepareStatement(saleQuery);
      saleStmt.setInt(1, id);
      ResultSet saleRs = saleStmt.executeQuery();

      if (saleRs.next()) {
        double salePrice = saleRs.getDouble("sale_price");
        price.setText(String.valueOf(salePrice));
      } else {
        price.clear();
      }

    } catch (SQLException e) {
      e.printStackTrace();
      showAlert("Error loading item details.");
    }
  }


  @FXML
  public void editItemOnSale(ActionEvent event) {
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
        String updateQuery = "REPLACE INTO SaleOverrides (item_id, sale_price) VALUES (?, ?)";
        PreparedStatement stmt = conn.prepareStatement(updateQuery);
        stmt.setInt(1, selectedItemId);
        stmt.setDouble(2, salePrice);
        stmt.executeUpdate();

        showAlert("Sale price updated successfully.");
      } catch (SQLException e) {
        e.printStackTrace();
        showAlert("Error updating sale price.");
      }

    } catch (NumberFormatException e) {
      showAlert("Invalid price format. Use a valid number.");
    }
  }

  @FXML
  public void DeleteItemOnSale(ActionEvent event) {
    if (selectedItemId == -1) {
      showAlert("Please select an item.");
      return;
    }

    try (Connection conn = DatabaseConnector.getConnection()) {
      conn.setAutoCommit(false);

      try {
        String deleteSaleQuery = "DELETE FROM SaleOverrides WHERE item_id = ?";
        PreparedStatement deleteSaleStmt = conn.prepareStatement(deleteSaleQuery);
        deleteSaleStmt.setInt(1, selectedItemId);
        deleteSaleStmt.executeUpdate();

        String deleteCategoryQuery = "DELETE FROM FoodItemCategories WHERE food_item_id = ? AND category_id = 8";
        PreparedStatement deleteCatStmt = conn.prepareStatement(deleteCategoryQuery);
        deleteCatStmt.setInt(1, selectedItemId);
        deleteCatStmt.executeUpdate();

        conn.commit();

        showAlert("Item removed from sales successfully.");
        resetView();

      } catch (SQLException e) {
        conn.rollback();
        e.printStackTrace();
        showAlert("Error deleting sale item.");
      }

    } catch (SQLException e) {
      e.printStackTrace();
      showAlert("Database error.");
    }
  }

  private void resetView() {
    price.clear();
    CurrentPrice.setText("Current Price:");
    FoodItemName.setText("");
    lab.setImage(null);
    menuButton.setText("Choose Item From All Items");
    selectedItemId = -1;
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
