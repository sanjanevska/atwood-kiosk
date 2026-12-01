package org.example;

import java.util.ArrayList;
import java.util.List;


/**
 * Represents a popup recommendation containing a list of suggested items.
 */
public class RecommendedItems {
  private String popupId;
  private List<FoodItem> recommendedItems;

  /** Indicates whether the popup was dismissed by the user. */
  private boolean isDismissed;

  /** Stores information about the user’s interaction with the popup. */

  private String userInteraction;
  
  /**
    * Constructs a RecommendedItems object with the specified popup ID.
    *
    * @param popupId the unique ID of the recommendation popup
    */
  public RecommendedItems(String popupId) {
    this.popupId = popupId;
    this.recommendedItems = new ArrayList<>();
    this.isDismissed = false;
    this.userInteraction = "";
  }
    /**
    * Marks the recommendation as dismissed.
    */
    
  public void markAsDismissed() {
    this.isDismissed = true;
  }
  
  /**
  * Records the user's interaction with the popup.
  *
  * @param interaction a description of the user interaction
  */
  public void recordInteraction(String interaction) {
    this.userInteraction = interaction;
  }
  
  /**
  * Adds an item to the list of recommended items.
  *
  * @param item the item to add
  */
  public void addRecommendedItem(FoodItem item) {
    this.recommendedItems.add(item);
  }
  
  /**
  * Removes an item from the list of recommended items.
  *
  * @param item the item to remove
  */
  public void removeRecommendedItem(FoodItem item) {
    this.recommendedItems.remove(item);
  }
  
  //  Getters and Setters

  public String getPopupId() {
    return popupId;
  }

  public void setPopupId(String popupId) {
    this.popupId = popupId;
  }

  public List<FoodItem> getRecommendedItems() {
    return recommendedItems;
  }

  public void setRecommendedItems(List<FoodItem> recommendedItems) {
    this.recommendedItems = recommendedItems;
  }

  public boolean isDismissed() {
    return isDismissed;
  }
  
  public void setDismissed(boolean dismissed) {
    isDismissed = dismissed;
  }

  public String getUserInteraction() {
    return userInteraction;
  }

  public void setUserInteraction(String userInteraction) {
    this.userInteraction = userInteraction;
  }
}
  