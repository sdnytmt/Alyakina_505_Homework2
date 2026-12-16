package ru.itis.marketplace.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.marketplace.model.User;
import ru.itis.marketplace.service.UserService;
import ru.itis.marketplace.util.Web;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class UserServlet extends HttpServlet {
    private final UserService userService = new UserService();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if ("PATCH".equalsIgnoreCase(req.getMethod())) {
            doPatch(req, resp);
        } else {
            super.service(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String idParam = req.getParameter("id");
        if (idParam == null) {
            Web.error(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Ошибка: укажите id пользователя");
            return;
        }
        Integer id = Web.parseInt(idParam);
        if (id == null) {
            Web.error(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Ошибка: id должен быть числом");
            return;
        }
        User user = userService.getById(id);
        if (user == null) {
            // для браузера это forward на error.jsp со статусом 404
            Web.error(req, resp, HttpServletResponse.SC_NOT_FOUND, "Пользователь с id " + id + " не найден");
            return;
        }
        if (Web.mode(req) == Web.Mode.HTML) {
            req.setAttribute("userId", id);
            req.setAttribute("user", user);
            Web.forward(req, resp, "user-profile.jsp");
            return;
        }
        Web.text(req, resp, HttpServletResponse.SC_OK).println("id: " + id + ", имя: " + user.getName()
                + ", email: " + user.getEmail() + ", статус: " + user.getStatus());
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<String, String> body = readBody(req);
        updateProfile(req, resp, req.getParameter("id"), body.get("name"), body.get("email"));
    }

    @Override
    protected void doPatch(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        updateStatus(req, resp, req.getParameter("id"), readBody(req).get("status"));
    }

    //формы умеют только гет и пост
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String method = req.getParameter("_method");
        if ("PUT".equalsIgnoreCase(method)) {
            updateProfile(req, resp, req.getParameter("id"), req.getParameter("name"), req.getParameter("email"));
        } else if ("PATCH".equalsIgnoreCase(method)) {
            updateStatus(req, resp, req.getParameter("id"), req.getParameter("status"));
        } else {
            Web.error(req, resp, HttpServletResponse.SC_METHOD_NOT_ALLOWED,
                    "Ошибка: укажите _method=PUT или _method=PATCH");
        }
    }

    private void updateProfile(HttpServletRequest req, HttpServletResponse resp,
                               String idParam, String name, String email) throws ServletException, IOException {
        Integer id = Web.parseInt(idParam);
        if (id == null || name == null || email == null) {
            Web.error(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Ошибка: нужны параметры id, name и email");
            return;
        }
        if (userService.getById(id) == null) {
            Web.error(req, resp, HttpServletResponse.SC_NOT_FOUND, "Пользователь с id " + id + " не найден");
            return;
        }
        userService.update(id, name, email);
        finishMutation(req, resp, id, "Профиль обновлён", "Профиль пользователя " + id + " обновлен");
    }

    private void updateStatus(HttpServletRequest req, HttpServletResponse resp,
                              String idParam, String status) throws ServletException, IOException {
        Integer id = Web.parseInt(idParam);
        if (id == null || status == null) {
            Web.error(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Ошибка: нужны параметры id и status");
            return;
        }
        if (userService.getById(id) == null) {
            Web.error(req, resp, HttpServletResponse.SC_NOT_FOUND, "Пользователь с id " + id + " не найден");
            return;
        }
        userService.updateStatus(id, status);
        finishMutation(req, resp, id, "Статус изменён на " + status,
                "Статус пользователя " + id + " изменен на " + status);
    }

    private void finishMutation(HttpServletRequest req, HttpServletResponse resp, int id,
                                String flash, String text) throws IOException {
        if (Web.mode(req) == Web.Mode.HTML) {
            Web.flash(req, flash);
            Web.redirect(req, resp, "/api/users?id=" + id);
        } else {
            Web.text(req, resp, HttpServletResponse.SC_OK).println(text);
        }
    }

    private Map<String, String> readBody(HttpServletRequest req) throws IOException {
        Map<String, String> params = new HashMap<>();
        String body = req.getReader().readLine();
        if (body != null) {
            for (String pair : body.split("&")) {
                String[] parts = pair.split("=", 2);
                if (parts.length == 2) {
                    params.put(URLDecoder.decode(parts[0], StandardCharsets.UTF_8),
                            URLDecoder.decode(parts[1], StandardCharsets.UTF_8));
                }
            }
        }
        return params;
    }
}
