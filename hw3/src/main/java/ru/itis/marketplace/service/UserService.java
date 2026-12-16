package ru.itis.marketplace.service;

import ru.itis.marketplace.model.User;

import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;

public class UserService {
    private static Map<Integer, User> users = new ConcurrentSkipListMap<>();

    static {
        users.put(1, new User("Даша", "dasha@mail.ru", "active"));
        users.put(2, new User("Рания", "rania@mail.ru", "active"));
        users.put(3, new User("Аня", "anya@mail.ru", "blocked"));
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
