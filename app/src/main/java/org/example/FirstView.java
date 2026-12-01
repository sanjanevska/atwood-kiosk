package org.example;


import javafx.scene.image.Image;

import java.util.List;

public class FirstView {
  private String selectedLanguage;
  private List<String> supportedLanguages;
  private String orderType;
  private List<String> paymentTypesAvailable;
  private List<Image> slideshowImages;

  public FirstView(List<String> supportedLanguages, List<String> 
      paymentTypesAvailable, List<Image> slideshowImages) {
    this.supportedLanguages = supportedLanguages;
    this.paymentTypesAvailable = paymentTypesAvailable;
    this.slideshowImages = slideshowImages;
    this.selectedLanguage = supportedLanguages.get(0);
  }

  public String getSelectedLanguage() {
    return selectedLanguage;
  }

  public void setSelectedLanguage(String selectedLanguage) {
    this.selectedLanguage = selectedLanguage;
  }

  public List<String> getSupportedLanguages() {
    return supportedLanguages;
  }

  public String getOrderType() {
    return orderType;
  }

  public void setOrderType(String orderType) {
    this.orderType = orderType;
  }

  public List<String> getPaymentTypesAvailable() {
    return paymentTypesAvailable;
  }

  public List<Image> getSlideshowImages() {
    return slideshowImages;
  }
}
