package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class categoryRepo {
  private final Connection connection = DatabaseConnector.getConnection();

  public List<Category> findAll() {
    List<Category> categories = new ArrayList<>();

    String query = "SELECT * FROM Category ORDER BY sort_order";

    try (PreparedStatement stmt = connection.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

      while (rs.next()) {
        Category category = new Category(
          rs.getString("name"),
          rs.getString("swedish_name"),
          rs.getInt("id"),
          rs.getString("image"),
          rs.getInt("sort_order")
        );
        categories.add(category);
      }

    } catch (SQLException e) {
      e.printStackTrace();
    }

    return categories;
  }
}
