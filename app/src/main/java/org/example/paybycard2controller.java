package org.example;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import java.net.URL;
import java.util.Random;
import java.util.ResourceBundle;
import java.io.IOException;

public class paybycard2controller implements Initializable {

    @FXML
    private Label processingLabel;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        ResourceBundle bundle = LanguageManager.getBundle();
        processingLabel.setText(bundle.getString("label.processingLabel"));

        PauseTransition delay = new PauseTransition(Duration.seconds(1));
        delay.setOnFinished(event -> {
            Random random = new Random();
            double chance = random.nextDouble();

            String fxmlToLoad;
            if (chance < 2.0 / 3.0) {
                fxmlToLoad = "/layout/ordernumber_card.fxml";
            } else {
                fxmlToLoad = "/layout/paymentFailed.fxml";
            }

            try {
                Parent root = FXMLLoader.load(getClass().getResource(fxmlToLoad));
                Stage stage = (Stage) processingLabel.getScene().getWindow(); 
                stage.setScene(new Scene(root));
                stage.show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        delay.play();
}
    
}
