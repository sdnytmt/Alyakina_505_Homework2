package ru.itis.marketplace.service;

import java.util.HashMap;
import java.util.Map;

public class ProductService {
    private static Map<Integer, String> products = new HashMap<>();
    private static int nextId = 1;

    static {
        products.put(nextId++, "Ноутбук");
        products.put(nextId++, "Смартфон");
        products.put(nextId++, "Наушники");
        products.put(nextId++, "Клавиатура");
        products.put(nextId++, "Мышь");
    }

    public Map<Integer, String> getAll() {
        return products;
    }

    public String getById(int id) {
        return products.get(id);
    }

    public void add(String name) {
        products.put(nextId++, name);
    }

    public int count() {
        return products.size();
    }
}
