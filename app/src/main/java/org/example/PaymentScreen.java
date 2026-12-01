package org.example;


import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class PaymentScreen extends Application {

  @Override
public void start(Stage stage) {
    stage.setTitle("Select Payment Method");

    Button cardBtn = new Button("Pay with Card");
    Button cashBtn = new Button("Pay at Register");

    cardBtn.setOnAction(e -> showCardSelectionWindow());
    cashBtn.setOnAction(e -> {
      PaymentOption cash = new PayAtRegister("cash.png");
      cash.processPayment();
    });

    VBox vbox = new VBox(20, cardBtn, cashBtn);
    vbox.setStyle("-fx-alignment: center; -fx-padding: 50px;");

    stage.setScene(new Scene(vbox, 400, 300));
    stage.show();
}

private void showCardSelectionWindow() {
    Stage cardStage = new Stage();
    cardStage.setTitle("Select Card Type");

    Label label = new Label("Choose your card type:");
    ComboBox<String> cardTypes = new ComboBox<>();
    cardTypes.getItems().addAll("Visa", "MasterCard", "American Express");
    cardTypes.setValue("Visa");

    Button proceedBtn = new Button("Proceed with Payment");
    proceedBtn.setOnAction(e -> {
      String selectedType = cardTypes.getValue();
      PaymentOption card = new CardPayment("card.png", selectedType);
      card.processPayment();
      cardStage.close();
    });

    VBox layout = new VBox(15, label, cardTypes, proceedBtn);
    layout.setStyle("-fx-alignment: center; -fx-padding: 30px;");
    Scene scene = new Scene(layout, 300, 200);
    cardStage.setScene(scene);
    cardStage.show();
  }

  public static void main(String[] args) {
    launch(args);
  }
}
