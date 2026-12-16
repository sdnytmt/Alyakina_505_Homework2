package ru.itis.marketplace.model;

public class Order {
    private final int number;
    private final String description;

    public Order(int number, String description) {
        this.number = number;
        this.description = description;
    }

    public int getNumber() {
        return number;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Заказ №" + number + ": " + description;
    }
}
