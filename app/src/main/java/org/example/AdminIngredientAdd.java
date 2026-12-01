package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AdminIngredientAdd {

    @FXML
    private TextField name;

    @FXML
    private TextField price;

    @FXML
    private TextField image;

    @FXML
    private TextField isremovable; 

    @FXML
    private void backtoadminpanel(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/adminpanelMain.fxml"));
            Parent adminPanelView = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(adminPanelView));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void addingredienttokiosk(ActionEvent event) {
        String nameValue = name.getText().trim();
        String priceStr = price.getText().trim();
        String imageValue = image.getText().trim();
        String isRemovableStr = isremovable.getText().trim();

        if (nameValue.isEmpty() || priceStr.isEmpty() || imageValue.isEmpty() || isRemovableStr.isEmpty()) {
            System.out.println("Please fill in all fields.");
            return;
        }

        boolean isRemovable = Boolean.parseBoolean(isRemovableStr);

        try (Connection conn = DatabaseConnector.getConnection()) {
            String sql = "INSERT INTO Ingredient (name, price, image, is_removable) VALUES (?, ?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, nameValue);
            stmt.setBigDecimal(2, new BigDecimal(priceStr));
            stmt.setString(3, imageValue);
            stmt.setBoolean(4, isRemovable);
            stmt.executeUpdate();
            System.out.println("Ingredient added successfully!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
