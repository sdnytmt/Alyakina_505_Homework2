package ru.itis.marketplace.model;

public class Review {
    private final int id;
    private final int productId;
    private final String text;

    public Review(int id, int productId, String text) {
        this.id = id;
        this.productId = productId;
        this.text = text;
    }

    public int getId() {
        return id;
    }

    public int getProductId() {
        return productId;
    }

    public String getText() {
        return text;
    }

    @Override
    public String toString() {
        return id + ". товар " + productId + ": " + text;
    }
}
