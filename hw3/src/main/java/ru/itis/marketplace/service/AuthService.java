package ru.itis.marketplace.service;

// мок-база
public class AuthService {
    public static final String ADMIN_LOGIN = "admin";
    public static final String ADMIN_PASSWORD = "secret";
    public static final String MODERATOR_LOGIN = "moderator";
    public static final String MODERATOR_PASSWORD = "moder";

    public boolean isAdmin(String login, String password) {
        return ADMIN_LOGIN.equals(login) && ADMIN_PASSWORD.equals(password);
    }

    public boolean isModerator(String login, String password) {
        return MODERATOR_LOGIN.equals(login) && MODERATOR_PASSWORD.equals(password);
    }
}
