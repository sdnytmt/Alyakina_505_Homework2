package ru.itis.marketplace.service;

import java.util.ArrayList;
import java.util.List;

public class CartService {
    private static List<Integer> cart = new ArrayList<>();

    public void add(int productId) {
        cart.add(productId);
    }

    public List<Integer> getAll() {
        return cart;
    }

    public boolean remove(int productId) {
        return cart.remove(Integer.valueOf(productId));
    }

    public void clear() {
        cart.clear();
    }
}
