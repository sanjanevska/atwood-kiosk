package org.example;

/**
 * Represents a dietary preference such as "Vegetarian", "Vegan" or "Gluten-free".
 */
public class DietaryPreference {
  private int id;
  private String name;
  private String swedishName;

  /**
   * Constructs a new DietaryPreference with the given ID and name.
   *
   * @param id   the unique identifier of the dietary preference
   * @param name the name of the dietary preference
   */
  public DietaryPreference(int id, String name, String swedishName) {
    this.id = id;
    this.name = name;
    this.swedishName = swedishName;
  }
  
  /**
   * Returns the ID of the dietary preference.
   *
   * @return the dietary preference ID
   */
  public int getId() {
    return id;
  }
  
  /**
   * Returns the name of the dietary preference.
   *
   * @return the name of the dietary preference
   */
  public String getName() {
    return name;
  }

  public String getSwedishName() {
    return swedishName;
  }
}

