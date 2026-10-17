package ru.itis.marketplace.service;

import ru.itis.marketplace.model.Review;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.atomic.AtomicInteger;

public class ReviewService {
    private static final Map<Integer, Review> reviews = new ConcurrentSkipListMap<>();
    private static final AtomicInteger nextId = new AtomicInteger(1);

    public int add(int productId, String text) {
        int id = nextId.getAndIncrement();
        reviews.put(id, new Review(id, productId, text));
        return id;
    }

    public boolean delete(int id) {
        return reviews.remove(id) != null;
    }

    public Collection<Review> getAll() {
        return reviews.values();
    }

    public int count() {
        return reviews.size();
    }
}
