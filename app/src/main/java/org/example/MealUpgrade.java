package org.example;

/**
 * class for upgrading an item to a meal.
 * I tried following the class diagram but am not sure about how it's supposed to work
 * the applicableToItem stuff is excluded because we said we would have isMealItem
 * as an attribute for food/side/drinkItem
 */

public class MealUpgrade {
  private int upgradeId;
  private String upgradeName;
  private String description;
  private double additionalCost;
  private boolean isSelected;

  /**
   * constructor of the MealUpgrade class.

   * @param upgradeId is the ID of the upgrade
   * @param name is the name
   * @param description is the description
   * @param cost is the additional cost of the upgrade
   */
  public MealUpgrade(int upgradeId, String name, String description, double cost) {
    setUpgradeId(upgradeId);
    setUpgradeName(name);
    setDescription(description);
    setAdditionalCost(cost);
  }

  private void setUpgradeId(int id) {
    upgradeId = id;
  }

  public int getUpgradeId() {
    return upgradeId;
  }

  private void setUpgradeName(String name) {
    upgradeName = name;
  }

  public String getUpgradeName() {
    return upgradeName;
  }

  private void setDescription(String desc) {
    description = desc;
  }

  public String getDescription() {
    return description;
  }

  private void setAdditionalCost(double cost) {
    additionalCost = cost;
  }

  public double getAdditionalCost() {
    return additionalCost;
  }

  public void selectUpgrade() {
    isSelected = true;
  }

  public void deselectUpgrade() {
    isSelected = false;
  }

  public boolean getIsSelected() {
    return isSelected;
  }
}
