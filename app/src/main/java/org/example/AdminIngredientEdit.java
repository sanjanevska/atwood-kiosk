package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.*;
import java.util.Optional;

public class AdminIngredientEdit {

  @FXML
  private MenuButton ingredientMenu;

  @FXML
  private TextField name;

  @FXML
  private TextField price;

  @FXML
  private TextField image;

  @FXML
  private TextField isremovable;

  private int selectedIngredientId = -1;

  @FXML
  private void initialize() {
    loadIngredients();
  }

  private void loadIngredients() {
    try (Connection conn = DatabaseConnector.getConnection()) {
      String sql = "SELECT id, name FROM Ingredient ORDER BY name ASC";
      PreparedStatement stmt = conn.prepareStatement(sql);
      ResultSet rs = stmt.executeQuery();

      while (rs.next()) {
        int id = rs.getInt("id");
        String ingName = rs.getString("name");

        MenuItem item = new MenuItem(ingName);
        item.setOnAction(e -> loadIngredientDetails(id));
        ingredientMenu.getItems().add(item);
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  private void loadIngredientDetails(int id) {
    try (Connection conn = DatabaseConnector.getConnection()) {
      String sql = "SELECT * FROM Ingredient WHERE id = ?";
      PreparedStatement stmt = conn.prepareStatement(sql);
      stmt.setInt(1, id);
      ResultSet rs = stmt.executeQuery();

      if (rs.next()) {
        selectedIngredientId = id;
        name.setText(rs.getString("name"));
        price.setText(rs.getBigDecimal("price").toPlainString());
        image.setText(rs.getString("image"));
        isremovable.setText(String.valueOf(rs.getBoolean("is_removable")));
        ingredientMenu.setText(rs.getString("name"));
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  @FXML
  private void addingredienttokiosk(ActionEvent event) {
    if (selectedIngredientId == -1) {
      System.out.println("Please select an ingredient first.");
      return;
    }

    String newName = name.getText().trim();
    String priceStr = price.getText().trim();
    String imageStr = image.getText().trim();
    String removableStr = isremovable.getText().trim();

    if (newName.isEmpty() || priceStr.isEmpty() || removableStr.isEmpty()) {
      System.out.println("Please fill in all fields.");
      return;
    }

    try (Connection conn = DatabaseConnector.getConnection()) {
      String updateSQL = "UPDATE Ingredient SET name = ?, price = ?, image = ?, is_removable = ? WHERE id = ?";
      PreparedStatement stmt = conn.prepareStatement(updateSQL);
      stmt.setString(1, newName);
      stmt.setBigDecimal(2, new BigDecimal(priceStr));
      stmt.setString(3, imageStr.isEmpty() ? null : imageStr);
      stmt.setBoolean(4, Boolean.parseBoolean(removableStr));
      stmt.setInt(5, selectedIngredientId);

      int rows = stmt.executeUpdate();
      if (rows > 0) {
        System.out.println("Ingredient updated successfully.");
      } else {
        System.out.println("Failed to update.");
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  @FXML
  private void deleteingredient(ActionEvent event) {
    if (selectedIngredientId == -1) {
      System.out.println("Please select an ingredient to delete.");
      return;
    }

    Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
    alert.setTitle("Confirm Delete");
    alert.setHeaderText(null);
    alert.setContentText("Are you sure you want to delete the ingredient \"" + name.getText() + "\"?");

    Optional<ButtonType> result = alert.showAndWait();
    if (result.isPresent() && result.get() == ButtonType.OK) {
      try (Connection conn = DatabaseConnector.getConnection()) {
        String deleteSQL = "DELETE FROM Ingredient WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(deleteSQL);
        stmt.setInt(1, selectedIngredientId);

        int rows = stmt.executeUpdate();
        if (rows > 0) {
          System.out.println("Ingredient deleted successfully.");
          clearFields();
          refreshIngredientMenu();
        } else {
          System.out.println("Delete failed.");
        }
      } catch (SQLException e) {
        e.printStackTrace();
      }
    }
  }

  private void clearFields() {
    selectedIngredientId = -1;
    name.clear();
    price.clear();
    image.clear();
    isremovable.clear();
    ingredientMenu.setText("Choose your Ingredient");
  }

  private void refreshIngredientMenu() {
    ingredientMenu.getItems().clear();
    loadIngredients();
  }

  @FXML
  private void backtoadminpanel(ActionEvent event) {
    try {
      Parent root = FXMLLoader.load(getClass().getResource("/layout/adminpanelIngredient.fxml"));
      Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
      stage.setScene(new Scene(root));
      stage.show();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
