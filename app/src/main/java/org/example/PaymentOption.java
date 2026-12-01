package org.example;

public abstract class PaymentOption {
  protected String methodName;
  protected String swedishMethodName;
  protected String methodImage;

  public PaymentOption(String methodName, String swedishMethodName, String methodImage) {
    this.methodName = methodName;
    this.swedishMethodName = swedishMethodName;
    this.methodImage = methodImage;
  }

  public abstract void processPayment();
}

