package org.example;

import java.util.Objects;

/**
 * Represents an allergen that might be contained in food.
 */
public final class Allergen {
  private String name;
  private String swedishName;
  private final int allergenId;


  public Allergen(String name, String swedishName, int id) {
    this.name = name;
    this.swedishName = swedishName;
    this.allergenId = id;
  }


  public String getName() {
    return name;
  }

  public String getSwedishName() {
    return swedishName;
  }

  /**
   * Returns the unique identifier of the allergen.
   *
   * @return the allergen ID
   */
  public int getId() {
    return allergenId;
  }

  @Override
  public String toString() {
    return name;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Allergen allergen)) return false;
    return allergenId == allergen.allergenId && Objects.equals(name, allergen.name);
  }

  @Override
  public int hashCode() {
    return Objects.hash(name, swedishName, allergenId);
  }
}
