package org.example;

public class CouponModel {
  private String code;
  private double discountPercent;

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }

  public double getDiscountPercent() {
    return discountPercent;
  }

  public void setDiscountPercent(double discountPercent) {
    if (discountPercent > 1) {
      this.discountPercent = discountPercent / 100.0;
    } else {
      this.discountPercent = discountPercent;
    }
  }
}
