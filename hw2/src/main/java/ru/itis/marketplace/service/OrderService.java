package ru.itis.marketplace.service;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private static List<String> orders = new ArrayList<>();

    private CartService cartService = new CartService();
    private ProductService productService = new ProductService();

    public String create() {
        List<Integer> productIds = cartService.getAll();
        if (productIds.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Integer id : productIds) {
            names.add(productService.getById(id));
        }
        String order = "Заказ №" + (orders.size() + 1) + ": " + String.join(", ", names);
        orders.add(order);
        cartService.clear();
        return order;
    }

    public List<String> getAll() {
        return orders;
    }
}
