package org.example;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;
import java.util.stream.Collectors;

public class MealEditFromCartController {

  @FXML private ImageView foodimage;
  @FXML private ImageView sideimage;
  @FXML private ImageView drinkimage;
  @FXML private VBox ingedientVbox;
  @FXML private VBox sidevbox;
  @FXML private VBox drinkvbox;
  @FXML private Button backButton;
  @FXML private Button savechangesbutton;
  @FXML private Label labelAdd;
  @FXML private Label labeltakeaway;
  @FXML private Label labeltakeaway1;

  private FoodItem foodItem;
  private FoodItem selectedSide;
  private FoodItem selectedDrink;

  private final List<String> addedIngredients = new ArrayList<>();
  private final List<String> removedIngredients = new ArrayList<>();
  private int cartItemId;

  private void loadImages() {
    if (foodItem == null) return;

    String originalPath = foodItem.getFoodImage();
    if (originalPath != null) {
      try {
        String number = originalPath.replaceAll(".*/meal(\\d+)\\.png", "$1");
        String newPath = "/images/" + number + ".png";
        foodimage.setImage(new Image(getClass().getResource(newPath).toExternalForm()));
      } catch (Exception e) {
        System.out.println("Error loading image from: " + originalPath);
        e.printStackTrace();
      }
    } else {
      System.out.println("FoodItem image path is null.");
    }
  }

  public void setCartItemId(int id) {
    this.cartItemId = id;
  }

  public int getCartItemId() {
    return cartItemId;
  }

  private void loadSidesAndDrinks() {
    sidevbox.getChildren().clear();
    drinkvbox.getChildren().clear();

    FoodItemRepo foodItemRepo = new FoodItemRepo();
    List<FoodItem> sides = foodItemRepo.findByCategory("Sides");
    List<FoodItem> drinks = foodItemRepo.findByCategory("Drinks");

    for (FoodItem side : sides) {
      try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/sidesDrinksMeal.fxml"));
        Node node = loader.load();
        SideDrinkItemController controller = loader.getController();

        controller.setData(side, switchedSide -> {
          selectedSide = switchedSide;
          System.out.println("Switched side: " + switchedSide.getFoodName());
          try {
            Image img = new Image(getClass().getResource(switchedSide.getFoodImage()).toExternalForm());
            sideimage.setImage(img);
          } catch (Exception e) {
            System.out.println("Failed to load switched side image: " + switchedSide.getFoodImage());
          }
        });


        sidevbox.getChildren().add(node);
      } catch (Exception e) {
        System.err.println("Error loading side item FXML: " + e.getMessage());
        e.printStackTrace();
      }
    }

    for (FoodItem drink : drinks) {
      try {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/sidesDrinksMeal.fxml"));
        Node node = loader.load();
        SideDrinkItemController controller = loader.getController();

        controller.setData(drink, switchedDrink -> {
          selectedDrink = switchedDrink;
          System.out.println("Switched drink: " + switchedDrink.getFoodName());
          try {
            Image img = new Image(getClass().getResource(switchedDrink.getFoodImage()).toExternalForm());
            drinkimage.setImage(img);
          } catch (Exception e) {
            System.out.println("Failed to load switched drink image: " + switchedDrink.getFoodImage());
          }
        });


        drinkvbox.getChildren().add(node);
      } catch (Exception e) {
        System.err.println("Error loading drink item FXML: " + e.getMessage());
        e.printStackTrace();
      }
    }
  }

  private void loadAllIngredients() {
    ingedientVbox.getChildren().clear();
    addedIngredients.clear();
    removedIngredients.clear();

    try {
      Connection connection = DatabaseConnector.getConnection();
      String query = "SELECT DISTINCT i.* FROM ItemIngredients ii " +
                    "JOIN Ingredient i ON ii.ingredient_id = i.id " +
                    "JOIN FoodItem f ON ii.item_id = f.id " +
                    "WHERE f.is_editable = TRUE";

      PreparedStatement stmt = connection.prepareStatement(query);
      ResultSet rs = stmt.executeQuery();

      List<Ingredient> editableIngredients = new ArrayList<>();
      while (rs.next()) {
        Ingredient ingredient = new Ingredient(
          rs.getInt("id"),
          rs.getString("name"),
          rs.getString("swedish_name"),
          rs.getString("image"),
          rs.getDouble("price")
        );
        editableIngredients.add(ingredient);
      }

      IngredientRepo ingredientRepo = new IngredientRepo();
      List<Ingredient> assignedToThisItem = ingredientRepo.getIngredientsForItem(foodItem.getFoodID());

      if (!assignedToThisItem.isEmpty()) {
        Label removeLabel = new Label("Remove ingredients:");
        ingedientVbox.getChildren().add(removeLabel);
        for (Ingredient ing : assignedToThisItem) {
          CheckBox cb = new CheckBox(ing.getName());
          cb.setSelected(true);
          cb.selectedProperty().addListener((obs, wasSelected, isNowSelected) -> {
            if (!isNowSelected) {
              removedIngredients.add(ing.getName());
            } else {
              removedIngredients.remove(ing.getName());
            }
          });
          ingedientVbox.getChildren().add(cb);
        }
      }

      List<Integer> assignedIds = assignedToThisItem.stream()
        .map(Ingredient::getId)
        .collect(Collectors.toList());

      List<Ingredient> toAdd = editableIngredients.stream()
        .filter(ing -> !assignedIds.contains(ing.getId()))
        .collect(Collectors.toList());

      if (!toAdd.isEmpty()) {
        Label addLabel = new Label("Add new ingredients:");
        ingedientVbox.getChildren().add(addLabel);
        for (Ingredient ing : toAdd) {
          CheckBox cb = new CheckBox(ing.getName());
          cb.setSelected(false);
          cb.selectedProperty().addListener((obs, wasSelected, isNowSelected) -> {
            if (isNowSelected) {
              addedIngredients.add(ing.getName());
            } else {
              addedIngredients.remove(ing.getName());
            }
          });
          ingedientVbox.getChildren().add(cb);
        }
      }

    } catch (Exception e) {
      e.printStackTrace();
    }
  }

  @FXML
  private void initialize() {
    backButton.setOnAction(e -> backButton.getScene().getWindow().hide());

    savechangesbutton.setOnAction(e -> {
      Cart cart = CartManager.getCurrentCart();

      Optional<Cart.CartItem> cartItemOptional = cart.getItemsWithIds().stream()
        .filter(ci -> ci.getCartItemId() == cartItemId)
        .findFirst();

      if (cartItemOptional.isPresent()) {
        Cart.CartItem cartItem = cartItemOptional.get();
        FoodItem itemToUpdate = cartItem.getFoodItem();

        itemToUpdate.setSelectedSide(selectedSide);
        itemToUpdate.setSelectedDrink(selectedDrink);

        itemToUpdate.getAddedIngredients().clear();
        itemToUpdate.getAddedIngredients().putAll(
          addedIngredients.stream().collect(Collectors.toMap(name -> name, name -> 1))
        );

        itemToUpdate.getRemovedIngredients().clear();
        itemToUpdate.getRemovedIngredients().addAll(removedIngredients);

        System.out.println("Changes saved to cart item ID: " + cartItemId);
      } else {
        System.out.println("Cart item with ID " + cartItemId + " not found.");
      }

      ((Stage) savechangesbutton.getScene().getWindow()).close();
    });
  }

  public void setFoodItem(FoodItem foodItem) {
    this.foodItem = foodItem;

    addedIngredients.clear();
    removedIngredients.clear();

    if (foodItem.getAddedIngredients() != null) {
      addedIngredients.addAll(foodItem.getAddedIngredients().keySet());
    }
    if (foodItem.getRemovedIngredients() != null) {
      removedIngredients.addAll(foodItem.getRemovedIngredients());
    }

    this.selectedSide = foodItem.getSelectedSide();
    this.selectedDrink = foodItem.getSelectedDrink();

    loadImages();
    loadAllIngredients();
    loadSidesAndDrinks();

    if (selectedSide != null) {
      try {
        sideimage.setImage(new Image(getClass().getResource(selectedSide.getFoodImage()).toExternalForm()));
      } catch (Exception e) {
        System.out.println("Failed to load selected side image.");
        e.printStackTrace();
      }
    } else {
      try {
        sideimage.setImage(new Image(getClass().getResource("/images/24.png").toExternalForm()));
      } catch (Exception e) {
        System.out.println("Failed to load default side image.");
        e.printStackTrace();
      }
    }

    if (selectedDrink != null) {
      try {
        drinkimage.setImage(new Image(getClass().getResource(selectedDrink.getFoodImage()).toExternalForm()));
      } catch (Exception e) {
        System.out.println("Failed to load selected drink image.");
        e.printStackTrace();
      }
    } else {
      try {
        drinkimage.setImage(new Image(getClass().getResource("/images/18.png").toExternalForm()));
      } catch (Exception e) {
        System.out.println("Failed to load default drink image.");
        e.printStackTrace();
      }
    }
  }
}
