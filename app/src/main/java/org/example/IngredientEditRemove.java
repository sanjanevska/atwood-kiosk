package org.example;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.net.URL;
import java.util.Locale;
import java.util.ResourceBundle;

public class IngredientEditRemove implements Initializable{

  @FXML
  private Label IngredientLabel;

  @FXML
  private ImageView ingredientImage;

  @FXML
  private CheckBox remove;

  @FXML
  private Label removelabel;

  private Ingredient ingredient;

  @FXML
  public void initialize(URL location, ResourceBundle resources) {
    ResourceBundle bundle = LanguageManager.getBundle();
    removelabel.setText(bundle.getString("label.remove"));
  }

  public void setData(Ingredient ingredient) {
    this.ingredient = ingredient;
    if (LanguageManager.getLocale() == Locale.ENGLISH) {
      IngredientLabel.setText(ingredient.getName());
    } else {
        IngredientLabel.setText(ingredient.getSwedishName());
    }

    try {
      String path = ingredient.getImagePath();
      Image image = new Image(getClass().getResource(path).toExternalForm());
      ingredientImage.setImage(image);
    } catch (Exception e) {
      System.out.println("Error loading image: " + ingredient.getImagePath());
      e.printStackTrace();
    }
  }

  @FXML
  private void removeitem() {
    if (remove.isSelected()) {
      System.out.println("Marked for removal: " + ingredient.getName());
    }
  }

  public boolean isMarkedForRemoval() {
    return remove.isSelected();
  }

  public String getIngredientName() {
    return this.ingredient.getName();
  }

  public Ingredient getIngredient() {
    return this.ingredient;
  }

  public CheckBox getCheckBox() {
    return remove;
  }

}
