package ru.itis.marketplace.service;

import ru.itis.marketplace.model.Order;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class OrderService {
    private static final List<Order> orders = new CopyOnWriteArrayList<>();

    private final CartService cartService = new CartService();
    private final ProductService productService = new ProductService();

    public synchronized Order create(List<Integer> cart) {
        if (cart.isEmpty()) {
            return null;
        }
        List<String> names = new ArrayList<>();
        for (Integer id : cart) {
            names.add(productService.getById(id));
        }
        Order order = new Order(orders.size() + 1, String.join(", ", names));
        orders.add(order);
        cartService.clear(cart);
        return order;
    }

    public List<Order> getAll() {
        return orders;
    }

    public int count() {
        return orders.size();
    }
}
