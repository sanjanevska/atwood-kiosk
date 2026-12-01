package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Button;
import javafx.event.ActionEvent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import org.example.DatabaseConnector;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.util.List;

public class AdminFoodIngredientController {

  @FXML
  private MenuButton allingredients;

  @FXML
  private MenuButton currentlyaddedingredients;

  @FXML
  private Label currentingredients;

  @FXML
  private Button back;

  public static java.util.List<String> selectedIngredients = new java.util.ArrayList<>();
  private int foodId;
  private List<String> allAvailableIngredients = new ArrayList<>();
  
  @FXML
  public void initialize() {
    fetchIngredientsFromDatabase();
    loadAllIngredients();
    updateCurrentlyAddedUI();
  }
  public static void loadSelectedIngredientsForFood(int foodId) {
    selectedIngredients.clear();

    try (Connection connection = DatabaseConnector.getConnection()) {
      String query = "SELECT Ingredient.name FROM ItemIngredients " +
                     "JOIN Ingredient ON ItemIngredients.ingredient_id = Ingredient.id " +
                     "WHERE ItemIngredients.item_id = ?";
      PreparedStatement ps = connection.prepareStatement(query);
      ps.setInt(1, foodId);
      ResultSet rs = ps.executeQuery();

      while (rs.next()) {
        selectedIngredients.add(rs.getString("name"));
      }

    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  public void setFoodId(int foodId) {
    this.foodId = foodId;
    loadSelectedIngredientsForFood(foodId);
    updateCurrentlyAddedUI();
  }

  private void fetchIngredientsFromDatabase() {
    try {
      Connection conn = DatabaseConnector.getConnection();
      String query = "SELECT name FROM Ingredient";
      PreparedStatement stmt = conn.prepareStatement(query);
      ResultSet rs = stmt.executeQuery();

      allAvailableIngredients.clear();
      while (rs.next()) {
        allAvailableIngredients.add(rs.getString("name"));
      }

      rs.close();
      stmt.close();
      conn.close();
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  private void loadAllIngredients() {
    allingredients.getItems().clear();
    for (String ingredient : allAvailableIngredients) {
      MenuItem item = new MenuItem(ingredient);
      item.setOnAction(e -> addIngredient(ingredient));
      allingredients.getItems().add(item);
    }
  }

  private void addIngredient(String ingredient) {
    if (!selectedIngredients.contains(ingredient)) {
      selectedIngredients.add(ingredient);
      updateCurrentlyAddedUI();
    }
  }

  private void updateCurrentlyAddedUI() {
    currentingredients.setText(String.join(", ", selectedIngredients));
    currentlyaddedingredients.getItems().clear();
    for (String ingredient : selectedIngredients) {
      MenuItem item = new MenuItem(ingredient);
      item.setOnAction(e -> removeIngredient(ingredient));
      currentlyaddedingredients.getItems().add(item);
    }
  }

  private void removeIngredient(String ingredient) {
    selectedIngredients.remove(ingredient);
    updateCurrentlyAddedUI();
  }

    @FXML
    private void backtoadminpanel(ActionEvent event) {
    Stage stage = (Stage) back.getScene().getWindow();
    stage.close();
    }



  
}
