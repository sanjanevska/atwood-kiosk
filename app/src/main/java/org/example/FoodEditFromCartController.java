package org.example;

import java.util.*;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.sql.*;

public class FoodEditFromCartController {

  @FXML private Button backButton;
  @FXML private Button AddToCart;
  @FXML private VBox IngredientVbox;
  @FXML private VBox removableIngredientVbox;
  @FXML private ImageView image;

  private final List<IngredientEditRemove> removableIngredientControllers = new ArrayList<>();
  private final Map<String, Integer> addedIngredients = new HashMap<>();
  private final List<String> removedIngredients = new ArrayList<>();
  private FoodItem foodItem;
  private final Connection connection = DatabaseConnector.getConnection();
  private final List<IngredientEditController> ingredientControllers = new ArrayList<>();
  private int cartItemId;


  private final Map<String, IngredientEditController> ingredientEditMap = new HashMap<>();
  private final Map<String, CheckBox> removedIngredientCheckboxes = new HashMap<>();

  @FXML
  public void initialize() {
    backButton.setOnAction(event -> {
      Stage stage = (Stage) backButton.getScene().getWindow();
      stage.close();
    });

    AddToCart.setOnAction(event -> {
      addedIngredients.clear();
      removedIngredients.clear();


      for (IngredientEditController controller : ingredientControllers) {
        String name = controller.getIngredientName();
        int quantity = controller.getQuantity();
        if (quantity > 0) {
          addedIngredients.put(name, quantity);
        }
      }

      for (IngredientEditRemove controller : removableIngredientControllers) {
        if (controller.isMarkedForRemoval()) {
          removedIngredients.add(controller.getIngredientName());
        }
      }

      foodItem.getAddedIngredients().clear();
      foodItem.getAddedIngredients().putAll(addedIngredients);

      foodItem.getRemovedIngredients().clear();
      foodItem.getRemovedIngredients().addAll(removedIngredients);

      CartManager.getCurrentCart().replaceItem(cartItemId, foodItem);

      Stage stage = (Stage) AddToCart.getScene().getWindow();
      stage.close();

      System.out.println("Item updated in cart. Cart size: " + CartManager.getCurrentCart().getItems().size());
    });
  }

  private void populateEditForm() {
    if (foodItem == null) return;

    if (foodItem.getAddedIngredients() != null) {
      for (Map.Entry<String, Integer> entry : foodItem.getAddedIngredients().entrySet()) {
        String ingredient = entry.getKey();
        int quantity = entry.getValue();

        IngredientEditController controller = ingredientEditMap.get(ingredient);
        if (controller != null) {
          controller.setQuantity(quantity);
        }
      }
    }

    if (foodItem.getRemovedIngredients() != null) {
      for (String removed : foodItem.getRemovedIngredients()) {
        CheckBox checkBox = removedIngredientCheckboxes.get(removed);
        if (checkBox != null) {
          checkBox.setSelected(true);
        }
      }
    }
  }

  public void setFoodItem(FoodItem selectedFoodItem) {
    this.foodItem = selectedFoodItem;
    loadAllIngredients();
    loadRemovableIngredients();
    populateEditForm();

    String imageName = foodItem.getFoodImage();
    try {
      Image foodImage = new Image(getClass().getResource(imageName).toExternalForm());
      image.setImage(foodImage);
    } catch (Exception e) {
      System.out.println("Failed to load image: " + imageName);
      e.printStackTrace();
    }
  }

  private void loadAllIngredients() {
    try {
      String query = "SELECT DISTINCT i.* FROM ItemIngredients ii " +
                    "JOIN Ingredient i ON ii.ingredient_id = i.id " +
                    "JOIN FoodItem f ON ii.item_id = f.id " +
                    "WHERE f.is_editable = TRUE";

      PreparedStatement stmt = connection.prepareStatement(query);
      ResultSet rs = stmt.executeQuery();

      IngredientVbox.getChildren().clear();
      ingredientControllers.clear();

      while (rs.next()) {
        Ingredient ingredient = new Ingredient(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("swedish_name"),
            rs.getString("image"),
            rs.getDouble("price")
        );

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/IngredientEdit.fxml"));
        Parent root = loader.load();

        IngredientEditController controller = loader.getController();
        controller.setData(ingredient);

        IngredientVbox.getChildren().add(root);
        ingredientControllers.add(controller);
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }


  private void loadRemovableIngredients() {
    try {
      String query = "SELECT i.* FROM ItemIngredients ii JOIN Ingredient i ON ii.ingredient_id = i.id WHERE ii.item_id = ? AND i.is_removable = TRUE";
      PreparedStatement stmt = connection.prepareStatement(query);
      stmt.setInt(1, foodItem.getFoodID());
      ResultSet rs = stmt.executeQuery();

      while (rs.next()) {
        Ingredient ingredient = new Ingredient(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("swedish_name"),
            rs.getString("image"),
            rs.getDouble("price")
        );

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/IngredientEditRemove.fxml"));
        Parent root = loader.load();

        IngredientEditRemove controller = loader.getController();
        controller.setData(ingredient);

        removableIngredientVbox.getChildren().add(root);
        removableIngredientControllers.add(controller);

        removedIngredientCheckboxes.put(ingredient.getName(), controller.getCheckBox());
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public void setCartItemId(int cartItemId) {
    this.cartItemId = cartItemId;
  }
}
