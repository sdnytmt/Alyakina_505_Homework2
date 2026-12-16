package ru.itis.marketplace.model;

//геттеры для JSTL
public class CartItem {
    private final int id;
    private final String name;

    public CartItem(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
