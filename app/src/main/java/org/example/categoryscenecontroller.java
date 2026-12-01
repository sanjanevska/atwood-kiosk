package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class categoryscenecontroller {

  @FXML
  private ImageView categoryimage;

  @FXML
  private Label categoryname;

  public void setData(String name, String image) {
    categoryname.setText(name);
    categoryimage.setImage(new Image(image));
  }
}
