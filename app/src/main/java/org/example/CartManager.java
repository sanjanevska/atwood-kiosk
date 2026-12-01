package org.example;

import java.util.ArrayList;

public class CartManager {
    private static Cart currentCart = new Cart();
    private static final ArrayList<Cart> oldCarts = new ArrayList<>();

    public static Cart getCurrentCart() {
        return currentCart;
    }

    public static void newCart() {
        if (!currentCart.getItems().isEmpty()) {
            oldCarts.add(currentCart);
        }

        currentCart = new Cart();
    }

    public static int getCurrentOrderId() {
        return currentCart.getCartId();
    }

    public static ArrayList<Cart> getOldCarts() {
        return oldCarts;
    }
}
