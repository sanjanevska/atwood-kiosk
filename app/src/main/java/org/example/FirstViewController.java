package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.input.MouseEvent;

import java.io.IOException;
import java.util.Locale;
import java.util.ResourceBundle;

public class FirstViewController {

  @FXML
  private Button EatHere;

  @FXML
  private Button TakeAway;

  @FXML
  private Text English;

  @FXML
  private Text Swedish;

  @FXML private Button AdminPanel;

  @FXML
  private Text languageLabel;


    private String selectedLanguage = "English";

    @FXML
    private void initialize() {
        boolean loggedIn = AdminSession.isLoggedIn();
        AdminPanel.setVisible(loggedIn);
        AdminPanel.setManaged(loggedIn);
        loadLanguage("English");
    }

    @FXML
    private void handleLanguageSwitch(MouseEvent event) {
        Text clickedText = (Text) event.getSource();
        String selectedLanguage = clickedText.getText();

        if (selectedLanguage.equals("English") || selectedLanguage.equals("Engelska")) {
            loadLanguage("English");
        } else {
            loadLanguage("Swedish");
        }
    }

    private void loadLanguage(String language) {
        Locale locale = language.equals("Swedish") ? new Locale("sv") : Locale.ENGLISH;
        LanguageManager.setLocale(locale);
        ResourceBundle bundle = LanguageManager.getBundle();

        EatHere.setText(bundle.getString("button.eatHere"));
        TakeAway.setText(bundle.getString("button.takeAway"));
        English.setText(bundle.getString("language.english"));
        Swedish.setText(bundle.getString("language.swedish"));
        languageLabel.setText(bundle.getString("label.languages"));


        System.out.println("Language switched to: " + language);
    }

    @FXML
    private void handleCustomerOption(ActionEvent event) {
        Button clickedButton = (Button) event.getSource();
        String customerOption = clickedButton.getText();

        App.customerOption = customerOption;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/MainView.fxml"));
            Parent mainView = loader.load();
            
            Scene scene = new Scene(mainView);
            scene.getStylesheets().add(getClass().getResource("/css/mainview.css").toExternalForm());
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    private void GoToAdminPanel(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/layout/adminpanelMain.fxml"));
            Parent adminView = loader.load();

            Scene scene = new Scene(adminView);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
