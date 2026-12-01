package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class IngredientRepo {

  public List<Ingredient> getAllIngredients() {
    List<Ingredient> ingredients = new ArrayList<>();
    String query = "SELECT id, name, swedish_name, image, price FROM Ingredient";

    try (Connection conn = DatabaseConnector.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

      while (rs.next()) {
        int id = rs.getInt("id");
        String name = rs.getString("name");
        String swedishName = rs.getString("swedish_name");
        String imagePath = rs.getString("image");
        double extraPrice = rs.getDouble("price");

        Ingredient ingredient = new Ingredient(id, name, swedishName, imagePath, extraPrice);
        ingredients.add(ingredient);
      }

    } catch (SQLException e) {
      e.printStackTrace();
    }

    return ingredients;
  }
  
  public List<Ingredient> getIngredientsForItem(int foodItemId) {
    List<Ingredient> ingredients = new ArrayList<>();
    String query = """
      SELECT i.id, i.name, i.swedish_name, i.image, i.price
      FROM ItemIngredients ii
      JOIN Ingredient i ON ii.ingredient_id = i.id
      WHERE ii.item_id = ?
      """;

    try (Connection conn = DatabaseConnector.getConnection();
        PreparedStatement stmt = conn.prepareStatement(query)) {

      stmt.setInt(1, foodItemId);
      try (ResultSet rs = stmt.executeQuery()) {
        while (rs.next()) {
          int id = rs.getInt("id");
          String name = rs.getString("name");
          String swedishName = rs.getString("swedish_name");
          String imagePath = rs.getString("image");
          double extraPrice = rs.getDouble("price");

          ingredients.add(new Ingredient(id, name, swedishName, imagePath, extraPrice));
        }
      }

    } catch (SQLException e) {
      e.printStackTrace();
    }

    return ingredients;
  }

}
