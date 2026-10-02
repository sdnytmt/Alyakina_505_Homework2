package ru.itis.marketplace.service;

import ru.itis.marketplace.model.User;

import java.util.HashMap;
import java.util.Map;

public class UserService {
    private static Map<Integer, User> users = new HashMap<>();

    static {
        users.put(1, new User("Даша", "dasha@mail.ru", "active"));
        users.put(2, new User("Камиль", "kamil@mail.ru", "active"));
        users.put(3, new User("Алина", "alina@mail.ru", "blocked"));
    }

    public User getById(int id) {
        return users.get(id);
    }

    public void update(int id, String name, String email) {
        User user = users.get(id);
        user.setName(name);
        user.setEmail(email);
    }

    public void updateStatus(int id, String status) {
        users.get(id).setStatus(status);
    }

    public int count() {
        return users.size();
    }
}
