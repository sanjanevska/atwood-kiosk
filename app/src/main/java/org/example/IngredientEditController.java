package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.Locale;
import java.util.ResourceBundle;

public class IngredientEditController {

  @FXML private ImageView ingredientImage;
  @FXML private Label IngredientLabel;
  @FXML private MenuButton quantityoptions;
  @FXML private Label additionalPriceLabel;

  private Ingredient ingredient;
  private int quantity = 0;

  public void setData(Ingredient ingredient) {
    this.ingredient = ingredient;
    if (LanguageManager.getLocale() == Locale.ENGLISH) {
      IngredientLabel.setText(ingredient.getName());
    } else {
      IngredientLabel.setText(ingredient.getSwedishName());
    }

    try {
      Image img = new Image(getClass().getResource(ingredient.getImagePath()).toExternalForm());
      ingredientImage.setImage(img);
    } catch (Exception e) {
      System.out.println("Image not found for: " + ingredient.getName());
    }

    setupQuantityMenu();

    updatePriceLabel();
  }

  private void setupQuantityMenu() {
    for (int i = 0; i <= 3; i++) {
      MenuItem item = new MenuItem(String.valueOf(i));
      int selectedQty = i;
      item.setOnAction(e -> {
        quantity = selectedQty;
        quantityoptions.setText(String.valueOf(quantity));
        updatePriceLabel();
      });
      quantityoptions.getItems().add(item);
    }

    quantityoptions.setText("0");
  }

  private void updatePriceLabel() {
    double totalExtra = ingredient.getExtraPrice() * quantity;
    additionalPriceLabel.setText("+" + totalExtra + " kr");
  }
  public double getIngredientPrice() {
    return ingredient.getExtraPrice();
  }
  public int getQuantity() {
    return quantity;
  }
  
  public String getIngredientName() {
    if (LanguageManager.getLocale() == Locale.ENGLISH) {
      return ingredient.getName();
    } else {
      return ingredient.getSwedishName();
    }
  }
  
  public void setQuantity(int quantity) {
    this.quantity = quantity;
    quantityoptions.setText(String.valueOf(quantity));
    updatePriceLabel();
  }

}
