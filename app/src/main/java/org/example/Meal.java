package org.example;

import java.util.ArrayList;

/**
 * class for a meal containing different food-/drink items.
 */
public class Meal {
  private int mealId;
  private String mealName;
  private String swedishName;
  private String mealImage;
  private FoodItem mainItem;
  private double basePrice;
  private ArrayList<FoodItem> sideOptions = new ArrayList<>();
  private ArrayList<FoodItem> drinkOptions = new ArrayList<>();

  /**
   * constructor for the Meal class.

   * @param mealId is the ID of the meal
   * @param mealName is the name of the meal
   * @param swedishName is the Swedish translation of the name
   * @param mealImage is the image for the meal
   * @param mainItem is the item that is the core of the meal
   * @param basePrice is the standard price, can be increased
   */
  public Meal(int mealId, String mealName, String swedishName, String mealImage, FoodItem mainItem, double basePrice) {
    setMealId(mealId);
    setMealName(mealName);
    setSwedishName(swedishName);
    setMealImage(mealImage);
    setMainItem(mainItem);
    setBasePrice(basePrice);
  }

  private void setMealId(int id) {
    mealId = id;
  }

  public int getMealId() {
    return mealId;
  }

  private void setMealName(String name) {
    mealName = name;
  }

  public String getMealName() {
    return mealName;
  }

  private void setSwedishName(String name) {
    this.swedishName = name;
  }

  public String getSwedishName() {
    return swedishName;
  }

  private void setMealImage(String image) {
    mealImage = image;
  }

  public String getMealImage() {
    return mealImage;
  }

  private void setMainItem(FoodItem item) {
    mainItem = item;
  }

  public FoodItem getMainItem() {
    return mainItem;
  }

  private void setBasePrice(double price) {
    basePrice = price;
  }

  public double getBasePrice() {
    return basePrice;
  }

  public void addSideOption(FoodItem option) {
    sideOptions.add(option);
    basePrice += option.getFoodPrice();
  }

  public void removeSideOption(FoodItem option) {
    sideOptions.remove(option);
    basePrice -= option.getFoodPrice();
  }

  public ArrayList<FoodItem> getSideOptions() {
    return sideOptions;
  }

  public void addDrinkOption(FoodItem drink) {
    drinkOptions.add(drink);
    basePrice += drink.getFoodPrice();
  }

  public void removeDrinkOption(FoodItem drink) {
    drinkOptions.remove(drink);
    basePrice -= drink.getFoodPrice();
  }

  public ArrayList<FoodItem> getDrinkOptions() {
    return drinkOptions;
  }

  /**
   * method for getting all the items included in the meal.

   * @return the array of items
   */
  public FoodItem[] getMealItems() {
    int size = 1 + sideOptions.size() + drinkOptions.size();

    FoodItem[] mealItems = new FoodItem[size];
    mealItems[0] = mainItem;
    int index = 1;

    for (FoodItem s : sideOptions) {
      mealItems[index++] = s;
    }

    for (FoodItem d : drinkOptions) {
      mealItems[index++] = d;
    }

    return mealItems;
  }

}
