package org.example;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;

public class FoodItem {
  private String foodName;
  private String swedishName;
  private int foodID;
  private String foodDescription;
  private String swedishDescription;
  private String foodImage;
  private double foodPrice;
  private List<Ingredient> ingredients;
  private List<Category> categories;
  private List<Allergen> allergens;
  private String portionSizesAvailable;
  private boolean isMealItem;
  private boolean isEditable;
  private String ingredientSelection;
  private int quantity = 1;
  private String image; 
  private Map<String, Integer> addedIngredients = new HashMap<>();
  private List<String> removedIngredients = new ArrayList<>();
  private boolean hasSale = false;
  private int cartItemID = 0;
  private FoodItem selectedSide;
  private FoodItem selectedDrink;
  private Map<String, Double> addedIngredientPrices = new HashMap<>();




  public FoodItem(String foodName, String swedishName, int foodID, String foodDescription, String swedishDescription, String foodImage,
                  double foodPrice, List<Ingredient> ingredients, List<Category> categories,
                  List<Allergen> allergens, String portionSizesAvailable, boolean isMealItem, boolean isEditable) {
        this.foodName = foodName;
        this.swedishName = swedishName;
        this.foodID = foodID;
        this.foodDescription = foodDescription;
        this.swedishDescription = swedishDescription;
        this.foodImage = foodImage;
        this.foodPrice = foodPrice;
        this.ingredients = ingredients;
        this.categories = categories;
        this.allergens = allergens;
        this.portionSizesAvailable = portionSizesAvailable;
        this.isMealItem = isMealItem;
        this.isEditable = isEditable;
    }

    public FoodItem(String pizza, int i, double v, String image, String small, boolean b, boolean bool) {
        this.foodName = pizza;
        this.foodID = i;
        this.foodDescription = image;
        this.foodImage = small;
        this.foodPrice = v;
        this.isMealItem = b;
        this.isEditable = bool;
    }
  
  
  public FoodItem() {
    this.ingredients = new ArrayList<>();
    this.categories = new ArrayList<>();
    this.allergens = new ArrayList<>();
  }

  // Getters
  public String getFoodName() { 
    return foodName; 
  }

  public String getSwedishName() {
    return swedishName;
  }

  public int getFoodID() { 
    return foodID; 
  }
  
  public String getFoodDescription() { 
    return foodDescription; 
  }

  public String getSwedishDescription() {
    return swedishDescription;
  }
  
  public String getFoodImage() { 
    return foodImage; 
  }
  
  public double getFoodPrice() { 
    return foodPrice; 
  }
  
  public List<Ingredient> getIngredients() { 
    return ingredients; 
  }
  
  public List<Category> getCategories() { 
    return categories; 
  }
  
  public List<Allergen> getAllergens() { 
    return allergens; 
  }
  
  public String getPortionSizesAvailable() { 
    return portionSizesAvailable; 
  }
  
  public int getQuantity() {
    return quantity;
  }

  public String getImage() {
    return image;
  }

  public boolean isMealItem() { 
    return isMealItem; 
  }
  public boolean isEditable() {
      return isEditable;
  }
  public int getCartItemID() {
    return cartItemID;
  }

  public Map<String, Double> getAddedIngredientPrices() {
    return addedIngredientPrices;
  }


  public FoodItem getSelectedSide() {
    return selectedSide;
  }

  public void setSelectedSide(FoodItem selectedSide) {
    this.selectedSide = selectedSide;
  }

  public FoodItem getSelectedDrink() {
    return selectedDrink;
  }

  public void setSelectedDrink(FoodItem selectedDrink) {
    this.selectedDrink = selectedDrink;
  }

  // Setters
  public void setFoodName(String foodName) { 
    this.foodName = foodName; 
  }

  public void setSwedishName(String swedishName) {
    this.swedishName = swedishName;
  }
    
  public void setFoodID(int foodID) { 
    this.foodID = foodID; 
  }
    
  public void setFoodDescription(String foodDescription) { 
    this.foodDescription = foodDescription; 
  }

  public void setSwedishDescription(String swedishDescription) {
    this.swedishDescription = swedishDescription;
  }
    
  public void setFoodImage(String foodImage) { 
    this.foodImage = foodImage; 
  }
  public void setOnSale(boolean hasSale) {
    this.hasSale = hasSale;
  }

  public void setEditable(boolean isEditable) {
    this.isEditable = isEditable;
  }

    
  public void setIngredients(List<Ingredient> ingredients) {
    this.ingredients = new ArrayList<>(ingredients);
  }

    
  public void setCategories(List<Category> categories) { 
    this.categories = categories; 
  }
    
  public void setAllergens(List<Allergen> allergens) { 
    this.allergens = allergens; 
  }
    
  public void setPortionSizesAvailable(String portionSizesAvailable) { 
    this.portionSizesAvailable = portionSizesAvailable; 
  }
    
  public void setMealItem(boolean mealItem) { 
    isMealItem = mealItem; 
  }

  public void setAddedIngredientPrices(Map<String, Double> prices) {
    this.addedIngredientPrices = prices;
  }
  
  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }

  public void setImage(String image) {
    this.image = image;
  }

  public void setHasSale(boolean hasSale) {
    this.hasSale = hasSale;
  }

  public boolean isOnSale() {
    return hasSale;
  }


  public void setFoodPrice(double foodPrice) {
      if (!hasSale) {
          hasSale = true;
      }
      this.foodPrice = foodPrice;
  }


  public boolean checkMealItem() {
    return this.isMealItem;
  }


  public void setIngredientSelection(String ingredientSelection) {
    this.ingredientSelection = ingredientSelection;
  }

  public void setCartItemID(int cartItemID) {
    this.cartItemID = cartItemID;
  }

  public String getIngredientSelection() {
    StringBuilder builder = new StringBuilder();

    Set<String> originalIngredientNames = ingredients != null
        ? ingredients.stream().map(Ingredient::getName).collect(Collectors.toSet())
        : new HashSet<>();

    for (Map.Entry<String, Integer> entry : addedIngredients.entrySet()) {
      if (!originalIngredientNames.contains(entry.getKey())) {
        builder.append(entry.getValue()).append("x ").append(entry.getKey()).append("\n");
      }
    }

    if (!removedIngredients.isEmpty()) {
      builder.append("remove: ").append(String.join(", ", removedIngredients));
    }

    return builder.toString();
  }

  public void addIngredient(String name, int quantity) {
    addedIngredients.put(name, addedIngredients.getOrDefault(name, 0) + quantity);
  }

  public void removeIngredient(String name) {
    if (!removedIngredients.contains(name)) {
      removedIngredients.add(name);
    }
  }

  public Map<String, Integer> getAddedIngredients() {
    return addedIngredients;
  }

  public List<String> getRemovedIngredients() {
    return removedIngredients;
  }

  public double getAddedIngredientsPrice(Map<String, Double> ingredientPrices) {
    double total = 0.0;
    for (Map.Entry<String, Integer> entry : addedIngredients.entrySet()) {
      String ingredientName = entry.getKey();
      int qty = entry.getValue();
      Double pricePerUnit = ingredientPrices.get(ingredientName);
      if (pricePerUnit != null) {
        total += pricePerUnit * qty;
      }
    }
    return total;
  }


  public static class IngredientQuantity {
    private int quantity;
    private double pricePerUnit;

    public IngredientQuantity(int quantity, double pricePerUnit) {
      this.quantity = quantity;
      this.pricePerUnit = pricePerUnit;
    }
    
    public int getQuantity() { return quantity; }
    public double getPricePerUnit() { return pricePerUnit; }
    public double getTotalPrice() { return quantity * pricePerUnit; }
    
    public void setQuantity(int quantity) { this.quantity = quantity; }
  }

  public void clearIngredients() {
    if (ingredients != null) {
      ingredients.clear();
    } else {
      ingredients = new ArrayList<>();
    }
  }
  
  public FoodItem clone() {
    FoodItem copy = new FoodItem();
    copy.setFoodID(this.foodID);
    copy.setFoodName(this.foodName);
    copy.setSwedishName(this.swedishName);
    copy.setFoodDescription(this.foodDescription);
    copy.setSwedishDescription(this.swedishDescription);
    copy.setFoodPrice(this.foodPrice);
    copy.setFoodImage(this.foodImage);
    copy.setOnSale(this.isOnSale());
    copy.setEditable(this.isEditable());

    copy.setIngredients(new ArrayList<>(this.ingredients));
    copy.setAllergens(new ArrayList<>(this.allergens));
    copy.setCategories(new ArrayList<>(this.categories));

    return copy;
  }
  
  public boolean hasCategory(String categoryName) {
    if (categories == null) return false;
    for (Category c : categories) {
      if (c.getName().equalsIgnoreCase(categoryName)) {
        return true;
      }
    }
    return false;
  }

  public String getMealSummary() {
    StringBuilder summary = new StringBuilder();

    if (selectedSide != null) {
      summary.append("Side: ").append(selectedSide.getFoodName()).append("\n");
    }

    if (selectedDrink != null) {
      summary.append("Drink: ").append(selectedDrink.getFoodName()).append("\n");
    }

    if (!addedIngredients.isEmpty() || !removedIngredients.isEmpty()) {
      summary.append("Ingredients:\n");

      for (String add : addedIngredients.keySet()) {
        summary.append("· Add ").append(add).append("\n");
      }

      for (String remove : removedIngredients) {
        summary.append("· Remove ").append(remove).append("\n");
      }
    }

    return summary.toString().trim();
  }


  public List<Ingredient> getEditableIngredients() {
    if (!isEditable) {
      return new ArrayList<>();
    }
    return ingredients;
  }

  public List<Ingredient> getIngredientsToDisplay(List<Ingredient> allAvailableIngredients) {
    List<Ingredient> displayList = new ArrayList<>();

    if (ingredients != null) {
      displayList.addAll(ingredients);
    }

    Set<String> existing = ingredients.stream()
      .map(Ingredient::getName)
      .collect(Collectors.toSet());

    for (String addedName : addedIngredients.keySet()) {
      if (!existing.contains(addedName)) {
        for (Ingredient ing : allAvailableIngredients) {
          if (ing.getName().equalsIgnoreCase(addedName)) {
            displayList.add(ing);
            break;
          }
        }
      }
    }

    return displayList;
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    if (selectedSide != null) {
      sb.append("Side: ").append(selectedSide.getFoodName()).append("\n");
    }
    if (selectedDrink != null) {
      sb.append("Drink: ").append(selectedDrink.getFoodName()).append("\n");
    }

    sb.append("Ingredients:\n\n");

    if (!addedIngredients.isEmpty()) {
      for (String ing : addedIngredients.keySet()) {
        sb.append("· Add ").append(ing).append("\n");
      }
      sb.append("\n");
    }

    if (!removedIngredients.isEmpty()) {
      for (String ing : removedIngredients) {
        sb.append("· Remove ").append(ing).append("\n");
      }
    }

    return sb.toString().trim();
  }

}
