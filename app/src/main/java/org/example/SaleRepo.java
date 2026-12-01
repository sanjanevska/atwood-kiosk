package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SaleRepo {

  public static class SaleItem {
    public String name;
    public String swedishName;
    public double salePrice;
    public String imagePath;

    public SaleItem(String name, String swedishName, double salePrice, String imagePath) {
      this.name = name;
      this.swedishName = swedishName;
      this.salePrice = salePrice;
      this.imagePath = imagePath;
    }
  }

  public List<SaleItem> getAllSaleItems() {
    List<SaleItem> saleItems = new ArrayList<>();

    String query = """
      SELECT i.name, i.swedish_name, s.sale_price, i.image
      FROM SaleOverrides s
      JOIN FoodItem i ON s.item_id = i.id
    """;

    try (Connection conn = DatabaseConnector.getConnection();
         PreparedStatement stmt = conn.prepareStatement(query);
         ResultSet rs = stmt.executeQuery()) {

      while (rs.next()) {
        String name = rs.getString("name");
        String swedishName = rs.getString("swedish_name");
        double salePrice = rs.getDouble("sale_price");
        String imagePath = rs.getString("image");

        saleItems.add(new SaleItem(name, swedishName, salePrice, imagePath));
      }

    } catch (SQLException e) {
      e.printStackTrace();
    }

    return saleItems;
  }
}
