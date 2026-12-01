package org.example;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class Cart {
  private static int nextCartId = 1;

  private int cartId;
  private static int nextCartItemId = 1; 


  public static class CartItem {
    private final int cartItemId;
    private FoodItem foodItem;

    public CartItem(int cartItemId, FoodItem foodItem) {
      this.cartItemId = cartItemId;
      this.foodItem = foodItem;
    }

    public int getCartItemId() {
      return cartItemId;
    }

    public FoodItem getFoodItem() {
      return foodItem;
    }

    public void setFoodItem(FoodItem foodItem) {
      this.foodItem = foodItem;
    }
  }

  private final List<CartItem> items;

  private CouponModel appliedCoupon = null;

  public Cart() {
    this.cartId = nextCartId++;
    this.items = new ArrayList<>();
  }

  public int getCartId() {
    return cartId;
  }

  /**
   * Adds a FoodItem to the cart and assigns it a unique cartItemId.
   */
  public void addItem(FoodItem item) {
    int newId = nextCartItemId++;
    CartItem cartItem = new CartItem(newId, item);
    items.add(cartItem);
  }

  /**
   * Removes the CartItem by cartItemId.
   * @return true if removed, false if not found.
   */
  public boolean removeItemByCartItemId(int cartItemId) {
    Iterator<CartItem> iterator = items.iterator();
    while (iterator.hasNext()) {
      CartItem ci = iterator.next();
      if (ci.getCartItemId() == cartItemId) {
        iterator.remove();
        return true;
      }
    }
    return false;
  }

  /**
   * Replace the FoodItem of a specific cart item by cartItemId.
   * @return true if replaced, false if not found.
   */
  public boolean replaceItem(int cartItemId, FoodItem updatedItem) {
    for (CartItem ci : items) {
      if (ci.getCartItemId() == cartItemId) {
        ci.setFoodItem(updatedItem);
        return true;
      }
    }
    return false;
  }

  /**
   * Update the quantity of a CartItem by cartItemId.
   * @return true if updated, false if not found.
   */
  public boolean updateQuantity(int cartItemId, int newQuantity) {
    if (newQuantity <= 0) return false;

    for (CartItem ci : items) {
      if (ci.getCartItemId() == cartItemId) {
        FoodItem fi = ci.getFoodItem();
        fi.setQuantity(newQuantity);
        return true;
      }
    }
    return false;
  }

  /**
   * Returns a list of FoodItems currently in cart (without IDs).
   */
  public List<FoodItem> getItems() {
    List<FoodItem> list = new ArrayList<>();
    for (CartItem ci : items) {
      list.add(ci.getFoodItem());
    }
    return list;
  }

  /**
   * Returns a copy of the list of CartItems (FoodItem + cartItemId).
   */
  public List<CartItem> getItemsWithIds() {
    return new ArrayList<>(items);
  }

  /**
   * Applies coupon if valid.
   * @return true if coupon applied, false otherwise.
   */
  public boolean applyCoupon(String code) {
    CouponModel coupon = CouponRepo.findValidCoupon(code);
    if (coupon != null) {
      this.appliedCoupon = coupon;
      return true;
    } else {
      this.appliedCoupon = null;
      return false;
    }
  }

  public CouponModel getAppliedCoupon() {
    return appliedCoupon;
  }

  public void removeCoupon() {
    appliedCoupon = null;
  }

  /**
   * Calculates the total price of items with quantities and applies coupon discount.
   */
  public double getTotalPrice() {
    double total = 0.0;
    for (CartItem ci : items) {
      FoodItem item = ci.getFoodItem();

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

      total += totalItemPrice;
    }

    if (appliedCoupon != null) {
      total *= (1.0 - appliedCoupon.getDiscountPercent());
    }
    return total;
  }
  
  public double getTotalPriceWithExtras() {
    return getTotalPrice();
  }


  /**
   * Returns the coupon discount as a percentage (0-100).
   */
  public double getCouponDiscountPercentage() {
    if (appliedCoupon != null) {
      return appliedCoupon.getDiscountPercent() * 100;
    }
    return 0;
  }

  /**
   * Clears all items from the cart.
   */
  public void clearCart() {
    items.clear();
    appliedCoupon = null;
  }
}
