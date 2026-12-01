package org.example;

public class CartItem {
  private int cartItemId;
  private FoodItem foodItem;
  private int quantity;

  public CartItem(int cartItemId, FoodItem foodItem, int quantity) {
    this.cartItemId = cartItemId;
    this.foodItem = foodItem;
    this.quantity = quantity;
  }

  public int getCartItemId() {
    return cartItemId;
  }

  public FoodItem getFoodItem() {
    return foodItem;
  }

  public int getQuantity() {
    return quantity;
  }

  public void setQuantity(int quantity) {
    this.quantity = quantity;
  }
}
