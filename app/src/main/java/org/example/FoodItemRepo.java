package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FoodItemRepo {
  private final Connection connection = DatabaseConnector.getConnection();
  private List<FoodItem> allFoodItems;

  public List<FoodItem> findAll() {
    Map<Integer, FoodItem> foodItemMap = new HashMap<>();

    String query = """
        SELECT
            fi.id AS food_id,
            fi.name AS food_name,
            fi.swedish_name AS swed_food_name,
            fi.price AS original_price,
            COALESCE(so.sale_price, fi.price) AS price,
            fi.amount,
            fi.image,
            fi.description,
            fi.swedish_description AS swedish_description,
            fi.portion_size,
            fi.is_main_item,
            fi.is_editable,

            i.id AS ingredient_id,
            i.name AS ingredient_name,
            i.swedish_name AS swed_ingredient_name,

            a.id AS allergen_id,
            a.name AS allergen_name,
            a.swedish_name AS swed_allergen_name,

            c.id AS category_id,
            c.name AS category_name,
            c.swedish_name AS swed_category_name,
            c.image AS category_image,
            c.sort_order

        FROM FoodItem fi
        LEFT JOIN SaleOverrides so ON fi.id = so.item_id
        LEFT JOIN ItemIngredients ii ON fi.id = ii.item_id
        LEFT JOIN Ingredient i ON ii.ingredient_id = i.id
        LEFT JOIN IngredientAllergens ia ON i.id = ia.ingredient_id
        LEFT JOIN Allergen a ON ia.allergen_id = a.id
        LEFT JOIN FoodItemCategories fic ON fi.id = fic.food_item_id
        LEFT JOIN Category c ON fic.category_id = c.id
        ORDER BY fi.id;
    """;

    try (PreparedStatement stmt = connection.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

      while (rs.next()) {
        int foodID = rs.getInt("food_id");

        FoodItem item = foodItemMap.get(foodID);
        if (item == null) {
          double originalPrice = rs.getDouble("original_price");
          double price = rs.getDouble("price");
          boolean hasSale = price < originalPrice;

          item = new FoodItem(
            rs.getString("food_name"),
            rs.getString("swed_food_name"),
            foodID,
            rs.getString("description"),
            rs.getString("swedish_description"),
            rs.getString("image"),
            price,
            new ArrayList<>(),
            new ArrayList<>(),
            new ArrayList<>(),
            rs.getString("portion_size"),
            rs.getBoolean("is_main_item"),
            rs.getBoolean("is_editable")
          );

          item.setHasSale(hasSale);

          foodItemMap.put(foodID, item);
        }

        String ingredientName = rs.getString("ingredient_name");
        String swedIngredientName = rs.getString("swed_ingredient_name");
        if (ingredientName != null && swedIngredientName != null) {
          Ingredient ingredient = new Ingredient(
            rs.getInt("ingredient_id"),
            ingredientName,
            swedIngredientName,
            rs.getString("image"),
            rs.getDouble("price")
          );
          if (!item.getIngredients().contains(ingredient)) {
            item.getIngredients().add(ingredient);
          }
        }

        String allergenName = rs.getString("allergen_name");
        String swedAllergenName = rs.getString("swed_allergen_name");
        if (allergenName != null && swedAllergenName != null) {
          Allergen allergen = new Allergen(
            allergenName,
            swedAllergenName,
            rs.getInt("allergen_id")
          );
          if (!item.getAllergens().contains(allergen)) {
            item.getAllergens().add(allergen);
          }
        }


        String categoryName = rs.getString("category_name");
        String swedCategoryName = rs.getString("swed_category_name");
        if (categoryName != null && swedCategoryName != null) {
          Category category = new Category(
            categoryName,
            swedCategoryName,
            rs.getInt("category_id"),
            rs.getString("category_image"),
            rs.getInt("sort_order")
          );
          if (!item.getCategories().contains(category)) {
            item.getCategories().add(category);
          }
        }
      }

    } catch (SQLException e) {
      e.printStackTrace();
    }

    return new ArrayList<>(foodItemMap.values());
  }
  
  public FoodItem findById(int foodID) {
    List<FoodItem> allItems = findAll();
    for (FoodItem item : allItems) {
      if (item.getFoodID() == foodID) {
        return item;
      }
    }
    return null;
  }

  public void applyActiveSales(List<FoodItem> foodItems) {
    String query = "SELECT item_id AS food_id, sale_price FROM SaleOverrides WHERE active = true";

    try (Connection conn = DatabaseConnector.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

      Map<Integer, Double> salesMap = new HashMap<>();
      while (rs.next()) {
        int foodID = rs.getInt("food_id");
        double salePrice = rs.getDouble("sale_price");
        salesMap.put(foodID, salePrice);
      }

      for (FoodItem item : foodItems) {
        if (salesMap.containsKey(item.getFoodID())) {
          item.setFoodPrice(salesMap.get(item.getFoodID()));
          item.setHasSale(true);
        } else {
          item.setHasSale(false);
        }
      }

    } catch (SQLException e) {
      e.printStackTrace();
    }
  }
  
  public List<FoodItem> getAllFoodItems() {
    return allFoodItems;
  }
  public void loadAllFoodItems() {
    this.allFoodItems = findAll();
  }

  public List<FoodItem> findEditableFoodItems() {
    return allFoodItems.stream()
      .filter(FoodItem::isEditable)
      .collect(Collectors.toList());
  }

  public List<FoodItem> findByCategory(String categoryName) {
    List<FoodItem> allItems = findAll();

    List<FoodItem> filtered = new ArrayList<>();
    for (FoodItem item : allItems) {
      for (Category category : item.getCategories()) {
        if (category.getName().equalsIgnoreCase(categoryName)) {
          filtered.add(item);
          break;
        }
      }
    }
    return filtered;
  }

}
