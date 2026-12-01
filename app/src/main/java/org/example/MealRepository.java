package org.example;

import java.util.ArrayList;
import java.util.List;

/**
 * MealRepository class provides a list Meal Item.
 * It includes Food items, side items, drinks options and image path.
 * This data is used by fronted to display the meal with images.
 */
public class MealRepository {

  /**
   * Return a list of sample Meal.
   * Each meal has a main food item, side option, drink options and iamge path.
   *
   * @return list of meal objects.
   */
  public static List<Meal> getallMeals() {
    List<Meal> meals = new ArrayList<>();
    
    // Main Food items
    FoodItem pizza = new FoodItem("Pizza", 102, 120.0, "1.png", "small", true, true);

    // Side Items
    FoodItem fries = new FoodItem("Fries", 201, 30.0, "3.png", "small", true, false);

    // Drink Items
    FoodItem cola = new FoodItem("Cola", 301, 20.0, "4.png", "small", true, false);

    // Meal: Burger combo
    Meal meal1 = new Meal(1001, "pizza set", "pizza set", "meal_pizza_set.png", pizza, 190);
    meal1.addSideOption(fries);
    meal1.addSideOption(cola);

    // add all meal to list
    meals.add(meal1);

    return meals;
  }
}






