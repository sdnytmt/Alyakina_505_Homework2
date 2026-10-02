package ru.itis.marketplace.service;

import java.util.HashMap;
import java.util.Map;

public class ReviewService {
    private static Map<Integer, String> reviews = new HashMap<>();
    private static int nextId = 1;

    public int add(int productId, String text) {
        int id = nextId++;
        reviews.put(id, "товар " + productId + ": " + text);
        return id;
    }

    public boolean delete(int id) {
        return reviews.remove(id) != null;
    }
}
