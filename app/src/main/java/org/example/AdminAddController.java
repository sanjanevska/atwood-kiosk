package org.example;

import java.io.IOException;
import java.sql.*;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class AdminAddController {

  @FXML private TextField pname;
  @FXML private TextField sname;
  @FXML private TextField pprice;
  @FXML private TextField pimage;
  @FXML private TextField pdescribtion;
  @FXML private TextField sdescribtion;
  @FXML private TextField pismain;
  @FXML private TextField pisedit;
  @FXML private MenuButton categories;
  @FXML private Button pickingredients;
  @FXML private Label ingredientsLabel;

  private int selectedCategoryId = -1;

  public void initialize() {
    loadCategories();
  }

  @FXML
  private void backtoadminpanel(ActionEvent event) {
    AdminFoodIngredientController.selectedIngredients.clear();
    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/adminpanelMain.fxml"));
      Parent view = loader.load();
      Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
      stage.setScene(new Scene(view));
      stage.show();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  @FXML
  private void pickingredients(ActionEvent event) {
    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/AdminFoodIngredient.fxml"));
      Parent view = loader.load();

      Stage popupStage = new Stage();
      popupStage.setTitle("Pick Ingredients");
      popupStage.initModality(Modality.APPLICATION_MODAL);
      popupStage.initOwner(((Node) event.getSource()).getScene().getWindow());
      popupStage.setScene(new Scene(view));
      popupStage.sizeToScene();

      popupStage.setOnShown(e -> {
        Stage parent = (Stage) ((Node) event.getSource()).getScene().getWindow();
        popupStage.setX(parent.getX() + parent.getWidth() / 2 - popupStage.getWidth() / 2);
        popupStage.setY(parent.getY() + parent.getHeight() / 2 - popupStage.getHeight() / 2);
      });

      popupStage.showAndWait();

      ingredientsLabel.setText(String.join(", ", AdminFoodIngredientController.selectedIngredients));

    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  private void loadCategories() {
    try (Connection conn = DatabaseConnector.getConnection()) {
      String query = "SELECT id, name FROM Category ORDER BY sort_order ASC";
      PreparedStatement stmt = conn.prepareStatement(query);
      ResultSet rs = stmt.executeQuery();

      while (rs.next()) {
        int categoryId = rs.getInt("id");
        String categoryName = rs.getString("name");

        MenuItem item = new MenuItem(categoryName);
        item.setOnAction(e -> {
          categories.setText(categoryName);
          selectedCategoryId = categoryId;
        });

        categories.getItems().add(item);
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  @FXML
  private void additemtokiosk(ActionEvent event) {
    String name = pname.getText();
    String swedishName = sname.getText();
    String description = pdescribtion.getText();
    String swedishDescription = sdescribtion.getText();
    String image = pimage.getText();
    double price = Double.parseDouble(pprice.getText());
    boolean isMain = Boolean.parseBoolean(pismain.getText());
    boolean isEditable = Boolean.parseBoolean(pisedit.getText());

    if (selectedCategoryId == -1) {
      System.out.println("No category selected");
      return;
    }

    try (Connection conn = DatabaseConnector.getConnection()) {
      String foodInsert = "INSERT INTO FoodItem (name, swedish_name, price, image, description, swedish_description, is_main_item, is_editable) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
      PreparedStatement stmt = conn.prepareStatement(foodInsert, Statement.RETURN_GENERATED_KEYS);
      stmt.setString(1, name);
      stmt.setString(2, swedishName);
      stmt.setDouble(3, price);
      stmt.setString(4, image);
      stmt.setString(5, description);
      stmt.setString(6, swedishDescription);
      stmt.setBoolean(7, isMain);
      stmt.setBoolean(8, isEditable);
      stmt.executeUpdate();

      ResultSet generatedKeys = stmt.getGeneratedKeys();
      if (generatedKeys.next()) {
        int foodItemId = generatedKeys.getInt(1);

        String categoryInsert = "INSERT INTO FoodItemCategories (food_item_id, category_id) VALUES (?, ?)";
        PreparedStatement catStmt = conn.prepareStatement(categoryInsert);
        catStmt.setInt(1, foodItemId);
        catStmt.setInt(2, selectedCategoryId);
        catStmt.executeUpdate();
        catStmt.close();

        String ingredientQuery = "INSERT INTO ItemIngredients (item_id, ingredient_id) VALUES (?, ?)";
        PreparedStatement ingredientStmt = conn.prepareStatement(ingredientQuery);

        for (String ingredientName : AdminFoodIngredientController.selectedIngredients) {
          String findIngredientIdQuery = "SELECT id FROM Ingredient WHERE name = ?";
          PreparedStatement findStmt = conn.prepareStatement(findIngredientIdQuery);
          findStmt.setString(1, ingredientName);
          ResultSet ingredientResult = findStmt.executeQuery();

          if (ingredientResult.next()) {
            int ingredientId = ingredientResult.getInt("id");
            ingredientStmt.setInt(1, foodItemId);
            ingredientStmt.setInt(2, ingredientId);
            ingredientStmt.addBatch();
          }

          findStmt.close();
        }

        ingredientStmt.executeBatch();
        ingredientStmt.close();

        AdminFoodIngredientController.selectedIngredients.clear();
      }
      stmt.close();

    } catch (SQLException e) {
      e.printStackTrace();
    }
  }
}
