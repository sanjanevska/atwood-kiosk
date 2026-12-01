package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

import java.util.function.Consumer;

public class SideDrinkItemController {

    @FXML private ImageView image;
    @FXML private Label sidename;
    @FXML private Button changesideordrink;


    private FoodItem foodItem;
    private Consumer<FoodItem> switchCallback;

    public void setData(FoodItem item, Consumer<FoodItem> callback) {
        this.foodItem = item;
        this.switchCallback = callback;

        sidename.setText(item.getFoodName());

        try {
            Image img = new Image(getClass().getResource(item.getFoodImage()).toExternalForm());
            image.setImage(img);
        } catch (Exception e) {
            System.out.println("Image not found: " + item.getFoodImage());
        }
    }

    @FXML
    private void changesideordrink() {
        if (switchCallback != null) {
            switchCallback.accept(foodItem);
        }
    }

    public FoodItem getFoodItem() {
        return foodItem;
    }

    
}
