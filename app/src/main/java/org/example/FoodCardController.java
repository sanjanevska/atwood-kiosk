package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class FoodCardController {
  @FXML private Label foodNameLabel;
  @FXML private Label foodPriceLabel;
  @FXML private ImageView foodImageView;

  public void setData(FoodItem item) {
    foodNameLabel.setText(item.getFoodName());
    foodPriceLabel.setText("SEK " + item.getFoodPrice());
    Image image = new Image(getClass().getResourceAsStream(item.getFoodImage()));
    foodImageView.setImage(image);
  }
}

