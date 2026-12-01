package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.text.Text;
import javafx.scene.text.Font;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class checkoutController {

  @FXML
  private Button backButton;

  @FXML
  private Button GoToPaymentOptions;

  @FXML
  private Button CancelOrder;

  @FXML
  private Button Coupon;

  @FXML
  private VBox ItemsInCart;

  @FXML
  private Label totalPriceLabel;

  @FXML private Button AdminButton;

  @FXML private Label sale;

  @FXML private Label cartLabel;


  private List<FoodItem> cartItems;

  public void setCartItems(List<FoodItem> cartItems) {
    this.cartItems = cartItems;
    displayCartItems();
  }

  private Stage stage;
  private Scene scene;
  private Cart cart = CartManager.getCurrentCart();
  double discount;

  @FXML
  private void initialize() {
    ResourceBundle bundle = LanguageManager.getBundle();
    CancelOrder.setText(bundle.getString("button.CancelOrder"));
    Coupon.setText(bundle.getString("button.redeemcoupons"));
    GoToPaymentOptions.setText(bundle.getString("button.checkout"));
    cartLabel.setText(bundle.getString("label.cart"));

    boolean loggedIn = AdminSession.isLoggedIn();
    AdminButton.setVisible(loggedIn);
    AdminButton.setManaged(loggedIn); 
    discount = cart.getCouponDiscountPercentage();
    displayCartItems();
    applySalePercentage(discount);
  }

  @FXML
  private void handleAdminButton(ActionEvent event) {
    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/adminpanelMain.fxml"));
      Parent adminRoot = loader.load();
      Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

      Scene scene = new Scene(adminRoot);
      stage.setScene(scene);
      stage.setTitle("Admin Panel");
      stage.show();

    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  private double computeTextHeight(String text, double wrappingWidth, Font font) {
    Text helper = new Text(text);
    helper.setFont(font);
    helper.setWrappingWidth(wrappingWidth);
    helper.setLineSpacing(0);
    return helper.getLayoutBounds().getHeight();
  }

  private void displayCartItems() {
    ItemsInCart.getChildren().clear();

    List<Cart.CartItem> items = cart.getItemsWithIds();

    for (Cart.CartItem cartItem : items) {
      FoodItem item = cartItem.getFoodItem();
      AnchorPane cartItemPane = new AnchorPane();
      cartItemPane.setPrefSize(460, 70);
      cartItemPane.setStyle("-fx-background-color: white; -fx-border-color: #ebcec7; -fx-border-width: 1;");

      Button edit = new Button("edit");
      edit.setPrefSize(45, 25);
      edit.setLayoutX(20);
      edit.setLayoutY(6);
      edit.setWrapText(true);
      edit.setStyle("-fx-text-fill: #865666; -fx-background-color: #ebcec7;");

      Button delete = new Button("del");
      delete.setPrefSize(45, 25);
      delete.setLayoutX(20);
      delete.setLayoutY(40);
      delete.setWrapText(true);
      delete.setStyle("-fx-text-fill: #865666; -fx-background-color: #ebcec7;");

      ImageView imageView = new ImageView();
      imageView.setFitWidth(70);
      imageView.setFitHeight(70);
      imageView.setLayoutX(85);
      imageView.setLayoutY(1);
      imageView.setPreserveRatio(true);
      try {
        Image image = new Image(getClass().getResourceAsStream(item.getFoodImage()));
        imageView.setImage(image);
      } catch (Exception e) {
        System.out.println("Error loading image for item: " + item.getFoodName());
      }

      Label nameLabel = new Label();
      if (LanguageManager.getLocale() == Locale.ENGLISH) {
        nameLabel.setText(item.getFoodName());
      } else {
        nameLabel.setText(item.getSwedishName());
      }
      nameLabel.setLayoutX(167);
      nameLabel.setLayoutY(12);
      nameLabel.setPrefSize(218, 18);
      nameLabel.setStyle("-fx-text-fill: #865666;");

      double basePrice = item.getFoodPrice();
      double extrasPrice = 0.0;
      if (item.getAddedIngredients() != null && !item.getAddedIngredients().isEmpty()) {
        for (Map.Entry<String, Integer> entry : item.getAddedIngredients().entrySet()) {
          String ingredientName = entry.getKey();
          int quantity = entry.getValue();
          double unitPrice = item.getAddedIngredientPrices().getOrDefault(ingredientName, 0.0);
          extrasPrice += unitPrice * quantity;
        }
      }
      double totalItemPrice = (basePrice + extrasPrice) * item.getQuantity();


      Label priceLabel = new Label(String.format("%.2f kr", totalItemPrice));
      priceLabel.setLayoutX(400);
      priceLabel.setLayoutY(25);
      priceLabel.setStyle("-fx-text-fill: #865666;");

      Label qtyLabel = new Label();
      if (LanguageManager.getLocale() == Locale.ENGLISH) {
        qtyLabel.setText("Qty: " + item.getQuantity());
      } else {
        qtyLabel.setText("Mgd: " + item.getQuantity());
      }
      qtyLabel.setLayoutX(335);
      qtyLabel.setLayoutY(2);
      qtyLabel.setStyle("-fx-text-fill: #865666;");

      StringBuilder instructions = new StringBuilder();

      if (item.getSelectedSide() != null) {
        FoodItem side = item.getSelectedSide();
        instructions.append("Side: ").append(side.getFoodName()).append("\n");
      }

      if (item.getSelectedDrink() != null) {
        FoodItem drink = item.getSelectedDrink();
        instructions.append("Drink: ").append(drink.getFoodName()).append("\n");
      }

      boolean hasIngredients = (item.getIngredientSelection() != null && !item.getIngredientSelection().isEmpty())
        || (item.getAddedIngredients() != null && !item.getAddedIngredients().isEmpty())
        || (item.getRemovedIngredients() != null && !item.getRemovedIngredients().isEmpty());

      if (hasIngredients) {
        instructions.append("Ingredients:\n");
      }

      if (item.getIngredientSelection() != null && !item.getIngredientSelection().isEmpty()) {
        instructions.append(item.getIngredientSelection()).append("\n");
      } else {
        if (item.getAddedIngredients() != null && !item.getAddedIngredients().isEmpty()) {
          for (Map.Entry<String, Integer> entry : item.getAddedIngredients().entrySet()) {
            instructions.append(entry.getValue()).append("x ").append(entry.getKey()).append("\n");
          }
        }
        if (item.getRemovedIngredients() != null && !item.getRemovedIngredients().isEmpty()) {
          for (String removed : item.getRemovedIngredients()) {
            instructions.append("remove: ").append(removed).append("\n");
          }
        }
      }

      Label instructionsLabel = new Label(instructions.toString().trim());
      instructionsLabel.setFont(new Font(10));
      instructionsLabel.setLayoutX(167);
      instructionsLabel.setLayoutY(27);
      double wrappingWidth = 218;
      instructionsLabel.setPrefWidth(wrappingWidth);
      instructionsLabel.setWrapText(true);
      double height = computeTextHeight(instructions.toString().trim(), wrappingWidth, instructionsLabel.getFont());
      instructionsLabel.setPrefHeight(height + 10);
      instructionsLabel.setStyle("-fx-text-fill: #865666;");

      MenuButton quantityMenu = new MenuButton();
      if (LanguageManager.getLocale() == Locale.ENGLISH) {
        quantityMenu.setText("Qty");
      } else {
        quantityMenu.setText("Mgd");
      }
      quantityMenu.setLayoutX(335);
      quantityMenu.setLayoutY(21);
      quantityMenu.setStyle("-fx-text-fill: #865666;-fx-background-color: #efcec7;");
      for (int i = 1; i <= 5; i++) {
        MenuItem option = new MenuItem(String.valueOf(i));
        option.setStyle("-fx-text-fill: #865666;");
        int finalI = i;
        option.setOnAction(e -> {
          item.setQuantity(finalI);

          if (LanguageManager.getLocale() == Locale.ENGLISH) {
            qtyLabel.setText("Qty: " + finalI);
          } else {
            qtyLabel.setText("Mgd: " + finalI);
          }

          cart.updateQuantity(cartItem.getCartItemId(), finalI); 
          displayCartItems();
        });


        quantityMenu.getItems().add(option);
      }

      edit.setOnAction(e -> {
        try {
          FXMLLoader loader;
          Parent root;
          Scene scene;
          Stage stage = new Stage();

          boolean isMeal = (item.getSelectedSide() != null && item.getSelectedDrink() != null);

          if (isMeal) {
            loader = new FXMLLoader(getClass().getResource("/layout/mealEditWindowFromCart.fxml"));
            root = loader.load();
            MealEditFromCartController controller = loader.getController();
            controller.setCartItemId(cartItem.getCartItemId());
            controller.setFoodItem(item);
          } else {
            loader = new FXMLLoader(getClass().getResource("/layout/foodEditCartWindow.fxml"));
            root = loader.load();
            FoodEditFromCartController controller = loader.getController();
            controller.setCartItemId(cartItem.getCartItemId());
            controller.setFoodItem(item);
          }

          scene = new Scene(root);
          scene.getStylesheets().add(getClass().getResource("/css/checkout.css").toExternalForm());

          stage.setScene(scene);
          stage.setTitle("Edit Item");
          stage.showAndWait();

          displayCartItems();

        } catch (IOException ex) {
          ex.printStackTrace();
        }
      });

      delete.setOnAction(e -> {
        cart.removeItemByCartItemId(cartItem.getCartItemId());
        displayCartItems();
      });

      cartItemPane.getChildren().addAll(edit, delete, imageView, nameLabel, priceLabel, instructionsLabel, qtyLabel, quantityMenu);
      ItemsInCart.getChildren().add(cartItemPane);
    }

    totalPriceLabel.setText(String.format("%.2f kr", cart.getTotalPriceWithExtras()));
  }



  @FXML private VBox cartDisplayArea;

  @FXML
  private void handleBackButton(ActionEvent event) throws IOException {
    switchScene(event, "/layout/MainView.fxml");
    scene.getStylesheets().add(getClass().getResource("/css/mainview.css").toExternalForm());
  }

  @FXML
  private void handleCheckoutButton(ActionEvent event) throws IOException {
    switchScene(event, "/layout/payByOptions.fxml");
  }

  @FXML
  private void handlecoupons(ActionEvent event) throws IOException {
    switchScene(event, "/layout/couponScreen.fxml");
  }

  @FXML
  private void handleCancelOrderButton(ActionEvent event) throws IOException {
    CartManager.getCurrentCart().clearCart();
    switchScene(event, "/layout/First_view.fxml");
  }

  private void switchScene(ActionEvent event, String fxmlPath) throws IOException {
    Parent root = FXMLLoader.load(getClass().getResource(fxmlPath));
    stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
    scene = new Scene(root);
    stage.setScene(scene);
    stage.show();
  }

  public void applySalePercentage(double percentage) {
    if (percentage > 0) {
      sale.setText("Sale: " + String.format("-%.0f%%", percentage));
    } else {
      sale.setText("");
    }
  }


  public void refresh() {
    displayCartItems();
  }

}
