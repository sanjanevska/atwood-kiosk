package org.example;

public class CardPayment extends PaymentOption {
  private String paymentType;
  private boolean paymentSuccessful;
  private int attemptsLeft;
  private boolean receiptSelected;
  private int estimatedWaitTime;

  public CardPayment(String methodImage, String paymentType) {
    super("Card", "Kort", methodImage);
    this.paymentType = paymentType;
    this.paymentSuccessful = false;
    this.attemptsLeft = 3;
    this.receiptSelected = false;
    this.estimatedWaitTime = 5;
  }

  @Override
  public void processPayment() {
    if (attemptsLeft > 0) {
      paymentSuccessful = true;
      System.out.println(paymentType + " payment successful.");
    } else {
      System.out.println("No attempts left for " + paymentType + ".");
    }
  }
}
