package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.HPos;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.io.InputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.Optional;


import javafx.scene.Group;

public class MainViewController {

  @FXML public Button addToCart;
  @FXML public Button CancelOrder;
  @FXML public Label ingredients;
  @FXML public Label popupfoodDescription;
  @FXML public Label popupfoodName;
  @FXML public ImageView popupfoodImage;
  @FXML public Label Maycontain;
  @FXML private VBox cartContainer;
  @FXML private Group popupFoodItem;
  @FXML private Spinner<Integer> quantityOfFood;
  @FXML private Button EditButton;
  @FXML private GridPane foodItemsContainer;
  @FXML private Button CheckCart;
  @FXML private HBox categoriesHBox;
  @FXML private Button adminButton;

  private VBox selectedCategoryBox;
  private FoodItem selectedFoodItem;
  private final FoodItemRepo foodItemRepo = new FoodItemRepo();
  private final categoryRepo categoryRepo = new categoryRepo();
  private List<FoodItem> cartItems = new ArrayList<>();
  private List<FoodItem> allItems;
  private List<Category> categoriesList; 
  private ResourceBundle bundle;

  @FXML
  public void initialize() {
    this.bundle = LanguageManager.getBundle();
    translateUI();

    boolean loggedIn = AdminSession.isLoggedIn();
    adminButton.setVisible(loggedIn);
    adminButton.setManaged(loggedIn); 
    loadFoodItemsFromDatabase();
    loadCategoriesFromDatabase();
    filterItemsByCategory("Meat");
    for (Node node : categoriesHBox.getChildren()) {
    if (node instanceof VBox) {
      VBox box = (VBox) node;
      Label label = (Label) box.getChildren().get(1);
      if (label.getText().equals("Meat")) {
        updateCategorySelection(box);
        break;
      }
    }
}

  }

  private void translateUI() {
    if (bundle != null) {
      addToCart.setText(bundle.getString("button.addToCart"));
      CancelOrder.setText(bundle.getString("button.CancelOrder"));
      CheckCart.setText(bundle.getString("button.CheckCart"));
      adminButton.setText(bundle.getString("button.adminPanel"));
      Maycontain.setText(bundle.getString("label.mayContain"));
      EditButton.setText(bundle.getString("button.edit"));
      ingredients.setText(bundle.getString("label.ingredients"));
    }
  }

  private void loadFoodItemsFromDatabase() {
    allItems = foodItemRepo.findAll();
    System.out.println("Food items loaded: " + allItems.size());
    displayProductCards(allItems);
  }

  private void loadCategoriesFromDatabase() {
    categoriesList = categoryRepo.findAll();
    categoriesHBox.getChildren().clear();
    System.out.println("Categories loaded: " + categoriesList.size());

    for (Category category : categoriesList) {
        System.out.println("Category: " + category.getName());
        VBox box;
        if (LanguageManager.getLocale() == Locale.ENGLISH) {
          box = createCategoryBox(category.getName(), category.getImage());
        } else {
          box = createCategoryBox(category.getSwedishName(), category.getImage());
        }
          box.setOnMouseClicked(e -> {
          filterItemsByCategory(category.getName());
          updateCategorySelection(box);});
          
          categoriesHBox.getChildren().add(box);
    }
  }


  private void filterItemsByCategory(String categoryName) {
    foodItemsContainer.getChildren().clear();

    List<FoodItem> filtered = allItems.stream()
      .filter(item -> item.getCategories().stream()
        .anyMatch(cat -> cat.getName().equals(categoryName)))
      .collect(Collectors.toList());

    displayProductCards(filtered);
  }


  private void createCategoryButtons() {
    categoriesHBox.getChildren().clear();

    for (Category category : categoriesList) {
      VBox box = createCategoryBox(category.getName(), category.getImage());
      box.setOnMouseClicked(e -> {
        filterItemsByCategory(category.getName());
        updateCategorySelection(box);
      });

      categoriesHBox.getChildren().add(box);
    }
  }
  private void updateCategorySelection(VBox clickedBox) {
    if (selectedCategoryBox != null) {
      selectedCategoryBox.setStyle("-fx-background-color: white;");
    }

    clickedBox.setStyle("-fx-background-color: white; -fx-border-color: #865666; -fx-border-width: 2; -fx-border-radius: 6;");

    selectedCategoryBox = clickedBox;
  }

  private void displayProductCards(List<FoodItem> products) {
    foodItemsContainer.getChildren().clear();
    foodItemsContainer.setHgap(15.0);
    foodItemsContainer.setVgap(15.0);
    foodItemsContainer.setAlignment(Pos.TOP_LEFT);
    foodItemsContainer.getRowConstraints().clear();
    foodItemsContainer.getColumnConstraints().clear();

    int columns = 5;
    double columnWidth = 100;
    for (int i = 0; i < columns; i++) {
      ColumnConstraints column = new ColumnConstraints();
      column.setPrefWidth(columnWidth);
      column.setMinWidth(columnWidth);
      column.setMaxWidth(columnWidth);
      column.setHalignment(HPos.CENTER);
      foodItemsContainer.getColumnConstraints().add(column);
    }

    int col = 0;
    int row = 0;

    for (FoodItem product : products) {
      VBox productCard = createFoodItemBox(product);
      productCard.setPrefWidth(110);
      productCard.setMaxWidth(100);
      productCard.setMinWidth(110);

      foodItemsContainer.add(productCard, col, row);
      col++;
      if (col >= columns) {
        col = 0;
        row++;
      }
    }
  }

  private VBox createCategoryBox(String name, String imagePath) {
    VBox box = new VBox();
    box.setAlignment(Pos.CENTER);

    double boxSize = 74;
    box.setPrefSize(boxSize, boxSize);
    box.setMinSize(boxSize, boxSize);
    box.setMaxSize(boxSize, boxSize);

    box.setStyle("-fx-background-color: white;");

    ImageView imageView; 

    InputStream is = getClass().getResourceAsStream(imagePath);
    if (is == null) {
      System.out.println("Category image not found: " + imagePath);
      InputStream fallbackStream = getClass().getResourceAsStream("/images/default.png");
      if (fallbackStream != null) {
        imageView = new ImageView(new Image(fallbackStream));
      } else {
        imageView = new ImageView();
      }
    } else {
      Image image = new Image(is);
      imageView = new ImageView(image);
    }

    imageView.setFitWidth(54);
    imageView.setFitHeight(54);
    imageView.setPreserveRatio(true);
    Label nameLabel = new Label(name);
    nameLabel.setStyle("-fx-font-size: 10; -fx-text-fill: #865666;");

    box.getChildren().addAll(imageView, nameLabel);
    box.setSpacing(2);

    return box;
  }

  private VBox createFoodItemBox(FoodItem item) {
    VBox box = new VBox();
    box.setAlignment(Pos.TOP_CENTER);

    double boxWidth = 150;
    double boxHeight = 160;
    box.setPrefSize(boxWidth, boxHeight);
    box.setMinSize(boxWidth, boxHeight);
    box.setMaxSize(boxWidth, boxHeight);
    box.setPadding(new Insets(10, 0, 0, 0));
    box.setStyle("-fx-background-color: white; -fx-background-radius: 10; -fx-border-color: #efcec7; -fx-border-radius: 10;");

    ImageView imageView = new ImageView(new Image(getClass().getResourceAsStream(item.getFoodImage())));
    double maxImageWidth = boxWidth - 22;
    double maxImageHeight = boxHeight - 80;

    imageView.setPreserveRatio(true);
    imageView.setFitWidth(maxImageWidth);
    imageView.setFitHeight(maxImageHeight);
    imageView.setPickOnBounds(true);
    imageView.setUserData(item);
    imageView.setOnMouseClicked(this::openPreviewWindow);

    Label nameLabel = new Label();

    if (LanguageManager.getLocale() == Locale.ENGLISH) {
      nameLabel.setText(item.getFoodName());
    } else {
      nameLabel.setText(item.getSwedishName());
    }
    nameLabel.setTextAlignment(TextAlignment.CENTER);
    nameLabel.setAlignment(Pos.CENTER);
    nameLabel.setPrefWidth(boxWidth - 20); 
    nameLabel.setStyle("-fx-text-fill: #865666;");
    nameLabel.setWrapText(true);
    nameLabel.setMaxHeight(36);
    nameLabel.setMinHeight(36);


    Label priceLabel = new Label(String.format("%.2f", item.getFoodPrice()));
    if (item.isOnSale()) {
      priceLabel.setStyle("-fx-text-fill: red;");
    } else {
      priceLabel.setStyle("-fx-text-fill: #865666;");
    }


    box.setSpacing(5);
    box.getChildren().addAll(imageView, nameLabel, priceLabel);
    return box;
  }

  @FXML
  public void openPreviewWindow(MouseEvent event) {
    ImageView clickedImage = (ImageView) event.getSource();
    selectedFoodItem = (FoodItem) clickedImage.getUserData();
    selectedFoodItem = new FoodItemRepo().findById(selectedFoodItem.getFoodID()).clone();

    if (LanguageManager.getLocale() == Locale.ENGLISH) {
      popupfoodDescription.setText(selectedFoodItem.getFoodDescription());
      popupfoodName.setText(selectedFoodItem.getFoodName());
      ingredients.setText(
        "Ingredients: " + selectedFoodItem.getIngredients().stream()
          .map(Ingredient::getName)
          .collect(Collectors.joining(", "))
      );
      Maycontain.setText(
        "May Contain: " + selectedFoodItem.getAllergens().stream()
          .map(Allergen::getName)
          .collect(Collectors.joining(", "))
      );
    } else {
      popupfoodDescription.setText(selectedFoodItem.getSwedishDescription());
      popupfoodName.setText(selectedFoodItem.getSwedishName());
      ingredients.setText(
        "Ingredienser: " + selectedFoodItem.getIngredients().stream()
          .map(Ingredient::getSwedishName)
          .collect(Collectors.joining(", "))
      );
      Maycontain.setText(
        "Kan innehalla: " + selectedFoodItem.getAllergens().stream()
          .map(Allergen::getSwedishName)
          .collect(Collectors.joining(", "))
      );
    }

    popupfoodImage.setImage(new Image(getClass().getResourceAsStream(selectedFoodItem.getFoodImage())));

    if (selectedFoodItem.hasCategory("Meal")) {
      FoodItemRepo repo = new FoodItemRepo();

      Optional<FoodItem> defaultSide = repo.findByCategory("Sides").stream()
        .filter(side -> side.getFoodName().equalsIgnoreCase("Fries"))
        .findFirst();

      Optional<FoodItem> defaultDrink = repo.findByCategory("Drinks").stream()
        .filter(drink -> drink.getFoodName().equalsIgnoreCase("Coca-Cola"))
        .findFirst();

      defaultSide.ifPresent(selectedFoodItem::setSelectedSide);
      defaultDrink.ifPresent(selectedFoodItem::setSelectedDrink);
    }

    addToCart.setOnAction(e -> {
      CartManager.getCurrentCart().addItem(selectedFoodItem);
      popupFoodItem.setVisible(false);
      System.out.println("Cart size: " + CartManager.getCurrentCart().getItems().size());
    });

    popupFoodItem.setVisible(true);
    EditButton.setVisible(selectedFoodItem.isEditable());
  }


  @FXML
  public void backToMainView(MouseEvent event) {
    popupFoodItem.setVisible(false);
  }

  @FXML
  public void goOutOfDescribtion(MouseEvent event) {
    popupFoodItem.setVisible(false);
  }

  @FXML
  private void handleEditButton() {
    openEditWindow();
  }

  @FXML
  private void handleCancelOrder(ActionEvent event) throws IOException {
    CartManager.getCurrentCart().clearCart();
    switchScene(event, "/layout/First_view.fxml");
  }

  private void switchScene(ActionEvent event, String fxmlPath) throws IOException {
    FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlPath), bundle);
    Parent root = loader.load();
    Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
    Scene scene = new Scene(root);
    stage.setScene(scene);
    stage.show();
  }

  @FXML
  private void handleCheckCart() {
    try {
      FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/layout/Checkout.fxml"), bundle);
      Parent checkoutRoot = fxmlLoader.load();

      checkoutController checkoutController = fxmlLoader.getController();
      checkoutController.setCartItems(cartItems);

      Scene scene = new Scene(checkoutRoot);
      scene.getStylesheets().add(getClass().getResource("/css/checkout.css").toExternalForm());

      Stage stage = (Stage) CheckCart.getScene().getWindow();
      stage.setScene(scene);
      stage.show();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  private void openEditWindow() {
    if (selectedFoodItem == null) {
      return; 
    }

    String selectedCategoryName = getSelectedCategoryName();

    String fxmlFile;
    if (selectedCategoryName != null && selectedCategoryName.equalsIgnoreCase("Meal")) {
      fxmlFile = "/layout/MealEditWindow.fxml";
    } else {
      fxmlFile = "/layout/FoodEditWindow.fxml";
    }

    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFile), bundle);
      Parent root = loader.load();

      if (fxmlFile.contains("MealEdit")) {
        MealEditController controller = loader.getController();
        controller.setFoodItem(selectedFoodItem);
      } else {
        FoodEditController controller = loader.getController();
        controller.setFoodItem(selectedFoodItem);
      }

      Stage stage = new Stage();
      stage.setScene(new Scene(root));
      stage.initModality(Modality.APPLICATION_MODAL);
      stage.setTitle("Edit Item");
      stage.showAndWait();
    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  private String getSelectedCategoryName() {
    if (selectedCategoryBox != null && selectedCategoryBox.getChildren().size() > 1) {
      Node labelNode = selectedCategoryBox.getChildren().get(1);
      if (labelNode instanceof Label) {
        return ((Label) labelNode).getText();
      }
    }
    return null;
  }

  @FXML
  private void handleAdminButton(ActionEvent event) {
    try {
      FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/adminpanelMain.fxml"), bundle);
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
}
