package org.example;

public class PayAtRegister extends PaymentOption {
  private int orderNumber;
  private boolean cashierInstructionShown;
  private boolean receiptSelected;

  public PayAtRegister(String methodImage) {
    super("Cash", "Kontant", methodImage);
    this.orderNumber = (int) (Math.random() * 1000);
    this.cashierInstructionShown = false;
    this.receiptSelected = false;
  }

  @Override
    public void processPayment() {
    System.out.println("Please pay at the register. Order #" + orderNumber);
    cashierInstructionShown = true;
  }
}

