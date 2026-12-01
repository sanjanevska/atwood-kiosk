package org.example;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.Node;
import javafx.event.ActionEvent;

import java.io.IOException;
import java.sql.*;
import java.util.HashMap;

public class AdminFoodEditController {

  @FXML
  private MenuButton PickFoodItem;

  @FXML
  private TextField pname;

  @FXML
  private TextField sname;

  @FXML
  private TextField pprice;

  @FXML
  private TextField pimage;

  @FXML
  private TextField pdescription;


  @FXML
  private TextField sdescription;

  @FXML
  private TextField pismain;

  @FXML
  private TextField pisedit;

  private final HashMap<MenuItem, Integer> menuItemIdMap = new HashMap<>();
  private int selectedFoodId = -1;

  @FXML
  public void initialize() {
    loadFoodItems();
  }

  private void loadFoodItems() {
    try (Connection connection = DatabaseConnector.getConnection()) {
      String query = "SELECT id, name FROM FoodItem ORDER BY name";
      Statement stmt = connection.createStatement();
      ResultSet rs = stmt.executeQuery(query);

      PickFoodItem.getItems().clear();
      menuItemIdMap.clear();

      while (rs.next()) {
        int id = rs.getInt("id");
        String name = rs.getString("name");

        MenuItem item = new MenuItem(name);
        item.setOnAction(e -> handleFoodSelection(id, name));

        PickFoodItem.getItems().add(item);
        menuItemIdMap.put(item, id);
      }

    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  private void handleFoodSelection(int foodId, String foodName) {
    PickFoodItem.setText(foodName);
    selectedFoodId = foodId;
    loadFoodDetails(foodId);
  }

  private void loadFoodDetails(int id) {
    try (Connection connection = DatabaseConnector.getConnection()) {
      String query = "SELECT * FROM FoodItem WHERE id = ?";
      PreparedStatement ps = connection.prepareStatement(query);
      ps.setInt(1, id);
      ResultSet rs = ps.executeQuery();

      if (rs.next()) {
        pname.setText(rs.getString("name"));
        sname.setText(rs.getString("swedish_name"));
        pprice.setText(String.valueOf(rs.getDouble("price")));
        pimage.setText(rs.getString("image"));
        pdescription.setText(rs.getString("description"));
        sdescription.setText(rs.getString("swedish_description"));
        pismain.setText(String.valueOf(rs.getBoolean("is_main_item")));
        pisedit.setText(String.valueOf(rs.getBoolean("is_editable")));
      }

      loadSelectedIngredientsForFood(id);

    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  private void loadSelectedIngredientsForFood(int foodId) {
    AdminFoodIngredientController.selectedIngredients.clear();

    try (Connection connection = DatabaseConnector.getConnection()) {
      String query = "SELECT Ingredient.name FROM ItemIngredients " +
                     "JOIN Ingredient ON ItemIngredients.ingredient_id = Ingredient.id " +
                     "WHERE ItemIngredients.item_id = ?";
      PreparedStatement ps = connection.prepareStatement(query);
      ps.setInt(1, foodId);
      ResultSet rs = ps.executeQuery();

      while (rs.next()) {
        AdminFoodIngredientController.selectedIngredients.add(rs.getString("name"));
      }

    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  @FXML
  private void backtoadminpanel(ActionEvent event) throws IOException {
    FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/adminpanelMain.fxml"));
    Scene scene = new Scene(loader.load());
    Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
    stage.setScene(scene);
    stage.show();
  }

  @FXML
  private void updateItem() {
    if (selectedFoodId == -1) return;

    try (Connection connection = DatabaseConnector.getConnection()) {
      String query = """
        UPDATE FoodItem SET 
          name = ?, swedish_name = ?, price = ?, image = ?, 
          description = ?, swedish_description = ?, 
          is_main_item = ?, is_editable = ? 
        WHERE id = ?
      """;
      PreparedStatement ps = connection.prepareStatement(query);
      ps.setString(1, pname.getText());
      ps.setString(2, sname.getText());
      ps.setDouble(3, Double.parseDouble(pprice.getText()));
      ps.setString(4, pimage.getText());
      ps.setString(5, pdescription.getText());
      ps.setString(6, sdescription.getText());
      ps.setBoolean(7, Boolean.parseBoolean(pismain.getText()));
      ps.setBoolean(8, Boolean.parseBoolean(pisedit.getText()));
      ps.setInt(9, selectedFoodId);
      ps.executeUpdate();

      updateIngredientsForFood(selectedFoodId, AdminFoodIngredientController.selectedIngredients);

    } catch (SQLException e) {
      e.printStackTrace();
    }
  }

  private void updateIngredientsForFood(int foodId, java.util.List<String> ingredients) throws SQLException {
    try (Connection conn = DatabaseConnector.getConnection()) {
      String deleteQuery = "DELETE FROM ItemIngredients WHERE item_id = ?";
      PreparedStatement deleteStmt = conn.prepareStatement(deleteQuery);
      deleteStmt.setInt(1, foodId);
      deleteStmt.executeUpdate();
      deleteStmt.close();

      String insertQuery = "INSERT INTO ItemIngredients (item_id, ingredient_id) VALUES (?, ?)";
      PreparedStatement insertStmt = conn.prepareStatement(insertQuery);

      for (String ingredientName : ingredients) {
        String findIdQuery = "SELECT id FROM Ingredient WHERE name = ?";
        PreparedStatement findStmt = conn.prepareStatement(findIdQuery);
        findStmt.setString(1, ingredientName);
        ResultSet rs = findStmt.executeQuery();

        if (rs.next()) {
          int ingredientId = rs.getInt("id");
          insertStmt.setInt(1, foodId);
          insertStmt.setInt(2, ingredientId);
          insertStmt.addBatch();
        }
        findStmt.close();
      }

      insertStmt.executeBatch();
      insertStmt.close();
    }
  }
  @FXML
  private void removeItemFromDatabase() {
    if (selectedFoodId == -1) return;

    try (Connection connection = DatabaseConnector.getConnection()) {

      String deleteIngredientsQuery = "DELETE FROM ItemIngredients WHERE item_id = ?";
      PreparedStatement delIngStmt = connection.prepareStatement(deleteIngredientsQuery);
      delIngStmt.setInt(1, selectedFoodId);
      delIngStmt.executeUpdate();
      delIngStmt.close();

      String deleteCategoriesQuery = "DELETE FROM FoodItemCategories WHERE food_item_id = ?";
      PreparedStatement delCatStmt = connection.prepareStatement(deleteCategoriesQuery);
      delCatStmt.setInt(1, selectedFoodId);
      delCatStmt.executeUpdate();
      delCatStmt.close();

      String query = "DELETE FROM FoodItem WHERE id = ?";
      PreparedStatement ps = connection.prepareStatement(query);
      ps.setInt(1, selectedFoodId);
      ps.executeUpdate();

      selectedFoodId = -1;
      PickFoodItem.setText("Pick food item");
      clearForm();

      loadFoodItems();

    } catch (SQLException e) {
      e.printStackTrace();
    }
  }


  private void clearForm() {
    pname.clear();
    sname.clear();
    pprice.clear();
    pimage.clear();
    pdescription.clear();
    sdescription.clear();
    pismain.clear();
    pisedit.clear();
    AdminFoodIngredientController.selectedIngredients.clear();
  }

  @FXML
  private void pickingredients() {
    if (selectedFoodId == -1) {
      Alert alert = new Alert(Alert.AlertType.WARNING);
      alert.setTitle("No Food Item Selected");
      alert.setHeaderText(null);
      alert.setContentText("Please select a food item first.");
      alert.showAndWait();
      return;
    }

    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/AdminFoodIngredient.fxml"));
      Scene scene = new Scene(loader.load());

      AdminFoodIngredientController controller = loader.getController();
      controller.setFoodId(selectedFoodId);

      Stage ingredientStage = new Stage();
      ingredientStage.setTitle("Select Ingredients");
      ingredientStage.initModality(Modality.APPLICATION_MODAL);
      ingredientStage.setScene(scene);
      ingredientStage.showAndWait();


    } catch (IOException e) {
      e.printStackTrace();
    }
  }
}
