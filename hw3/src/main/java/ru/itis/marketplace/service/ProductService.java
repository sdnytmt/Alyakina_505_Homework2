package ru.itis.marketplace.service;

import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ProductService {
    private static final Map<Integer, String> products = new ConcurrentSkipListMap<>();
    private static final AtomicInteger nextId = new AtomicInteger(1);

    static {
        products.put(nextId.getAndIncrement(), "Ноутбук");
        products.put(nextId.getAndIncrement(), "Смартфон");
        products.put(nextId.getAndIncrement(), "Наушники");
        products.put(nextId.getAndIncrement(), "Клавиатура");
        products.put(nextId.getAndIncrement(), "Мышь");
    }

    public Map<Integer, String> getAll() {
        return products;
    }

    public String getById(int id) {
        return products.get(id);
    }

    public void add(String name) {
        products.put(nextId.getAndIncrement(), name);
    }

    public int count() {
        return products.size();
    }
}
