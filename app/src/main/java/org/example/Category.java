package org.example;

/**
 * The Category class represents a product or item category.
 */

public class Category {
  private String name;
  private String swedishName;
  private int categoryId;
  private String image;
  private int sortOrder;

  
  /**
   * Constructor to initialize a Category object with all fields.
   */

  public Category(
      String name, String swedishName, int categoryId, 
      String image, int sortOrder) {
    this.name = name;
    this.swedishName = swedishName;
    this.categoryId = categoryId;
    this.image = image;
    this.sortOrder = sortOrder;

  }

  public String getName() {
    return name;
  }

  public String getSwedishName() {
    return swedishName;
  }

  public int getCategoryId() {
    return categoryId;
  }

  public String getImage() {
    return image;
  }
  
  public int getSortOrder() {
    return sortOrder;
  }

  @Override
  public String toString() {
    return "Category{" +
            "name='" + name + '\'' +
            ", swedishName='" + swedishName + '\'' +
            ", categoryId=" + categoryId +
            ", image='" + image + '\'' +
            ", sortOrder=" + sortOrder +
            '}';
  }
}
