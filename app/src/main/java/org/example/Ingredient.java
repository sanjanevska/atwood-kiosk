package org.example;

public class Ingredient {
  private int id;
  private String name;
  private String swedishName;
  private String imagePath;
  private double extraPrice;

  public Ingredient(int id, String name, String swedishName, String imagePath, double extraPrice) {
    this.id = id;
    this.name = name;
    this.swedishName = swedishName;
    this.imagePath = imagePath;
    this.extraPrice = extraPrice;
  }

  public String getName() { return name; }
  public String getSwedishName() { return swedishName; }
  public String getImagePath() { return imagePath; }
  public double getExtraPrice() { return extraPrice; }
  public int getId() { return id; }

  @Override
  public String toString() {
    return "Ingredient{" +
      "id=" + id +
      ", name='" + name + '\'' +
      ", swedishName='" + swedishName + '\'' +
      ", imagePath='" + imagePath + '\'' +
      ", extraPrice=" + extraPrice +
      '}';
  }


  @Override
  public boolean equals(Object o) {
    if (this == o) return true;
    if (!(o instanceof Ingredient)) return false;
    Ingredient that = (Ingredient) o;
    return this.id == that.id;
  }

  @Override
  public int hashCode() {
    return Integer.hashCode(id);
  }
}
