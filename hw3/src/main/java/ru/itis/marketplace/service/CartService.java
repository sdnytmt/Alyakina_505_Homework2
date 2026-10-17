package ru.itis.marketplace.service;

import ru.itis.marketplace.model.CartItem;

import java.util.ArrayList;
import java.util.List;

//в сессии, передается список
public class CartService {
    private final ProductService productService = new ProductService();

    public void add(List<Integer> cart, int productId) {
        cart.add(productId);
    }

    public boolean remove(List<Integer> cart, int productId) {
        return cart.remove(Integer.valueOf(productId));
    }

    public void clear(List<Integer> cart) {
        cart.clear();
    }

    public List<CartItem> getItems(List<Integer> cart) {
        List<CartItem> items = new ArrayList<>();
        for (Integer id : cart) {
            items.add(new CartItem(id, productService.getById(id)));
        }
        return items;
    }
}
