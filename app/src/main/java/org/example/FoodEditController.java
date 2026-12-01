package org.example;

import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ResourceBundle;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import java.net.URL;
import java.util.Random;
import java.io.IOException;

public class FoodEditController implements Initializable{

  @FXML private Button backButton;
  @FXML private Button AddToCart;
  @FXML private Label labeladd;
  @FXML private Label labelremove;
  @FXML private VBox IngredientVbox;
  @FXML private VBox removableIngredientVbox;
  @FXML private ImageView image;

  private List<IngredientEditRemove> removableIngredientControllers = new ArrayList<>();
  private final Map<String, Integer> addedIngredients = new HashMap<>();
  private final List<String> removedIngredients = new ArrayList<>();
  private FoodItem foodItem;
  private Connection connection = DatabaseConnector.getConnection();
  private List<IngredientEditController> ingredientControllers = new ArrayList<>();

  @FXML
  public void initialize(URL location, ResourceBundle resources) {
    ResourceBundle bundle = LanguageManager.getBundle();
    backButton.setText(bundle.getString("button.back"));
    AddToCart.setText(bundle.getString("button.addToCart"));
    labeladd.setText(bundle.getString("label.add"));
    labelremove.setText(bundle.getString("label.takeIngredient"));
    backButton.setOnAction(event -> {
      Stage stage = (Stage) backButton.getScene().getWindow();
      stage.close();
    });

    AddToCart.setOnAction(event -> {
      addedIngredients.clear();
      removedIngredients.clear();
      foodItem.getAddedIngredientPrices().clear();

      for (IngredientEditController controller : ingredientControllers) {
        String name = controller.getIngredientName();
        int quantity = controller.getQuantity();
        double price = controller.getIngredientPrice();

        if (quantity > 0) {
          addedIngredients.put(name, quantity);
          foodItem.getAddedIngredientPrices().put(name, price);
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

      CartManager.getCurrentCart().addItem(foodItem);

      Stage stage = (Stage) AddToCart.getScene().getWindow();
      stage.close();

      System.out.println("Item added from Edit View. Cart size: " + CartManager.getCurrentCart().getItems().size());
    });
  }



  public void setFoodItem(FoodItem selectedFoodItem) {
    this.foodItem = selectedFoodItem;
    loadAllIngredients();
    loadRemovableIngredients();

    String imageName = foodItem.getFoodImage();
    System.out.println("foodItem.getFoodImage(): " + foodItem.getFoodImage());

    String resourcePath = imageName;

    try {
      Image foodImage = new Image(getClass().getResource(resourcePath).toExternalForm());
      image.setImage(foodImage);
      System.out.println("Image loaded successfully!");
    } catch (Exception e) {
      System.out.println("Failed to load image at: " + resourcePath);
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
      }
    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  public String getIngredientSelectionsAsString() {
    StringBuilder builder = new StringBuilder();
    for (IngredientEditController controller : ingredientControllers) {
      builder.append(controller.getIngredientName())
            .append(":")
            .append(controller.getQuantity())
            .append(",");
    }
    if (builder.length() > 0) {
      builder.setLength(builder.length() - 1);
    }
    return builder.toString();
  }

}
