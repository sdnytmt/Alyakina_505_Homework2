package ru.itis.marketplace.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.itis.marketplace.model.User;
import ru.itis.marketplace.service.UserService;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/api/users")
public class UserServlet extends HttpServlet {
    private static final Logger log = LoggerFactory.getLogger(UserServlet.class);

    private UserService userService = new UserService();

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if ("PATCH".equalsIgnoreCase(req.getMethod())) {
            doPatch(req, resp);
        } else {
            super.service(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idParam = req.getParameter("id");
        log.info("GET /api/users, id={}", idParam);

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (idParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: укажите id пользователя");
            return;
        }
        int id = Integer.parseInt(idParam);
        User user = userService.getById(id);
        if (user == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Пользователь с id " + id + " не найден");
            return;
        }
        out.println("id: " + id + ", имя: " + user.getName() + ", email: " + user.getEmail()
                + ", статус: " + user.getStatus());
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idParam = req.getParameter("id");
        Map<String, String> body = readBody(req);
        String name = body.get("name");
        String email = body.get("email");
        log.info("PUT /api/users, id={}, name={}, email={}", idParam, name, email);

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (idParam == null || name == null || email == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: нужны параметры id, name и email");
            return;
        }
        int id = Integer.parseInt(idParam);
        if (userService.getById(id) == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Пользователь с id " + id + " не найден");
            return;
        }
        userService.update(id, name, email);
        out.println("Профиль пользователя " + id + " обновлен");
    }

    @Override
    protected void doPatch(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idParam = req.getParameter("id");
        String status = readBody(req).get("status");
        log.info("PATCH /api/users, id={}, status={}", idParam, status);

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (idParam == null || status == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: нужны параметры id и status");
            return;
        }
        int id = Integer.parseInt(idParam);
        if (userService.getById(id) == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Пользователь с id " + id + " не найден");
            return;
        }
        userService.updateStatus(id, status);
        out.println("Статус пользователя " + id + " изменен на " + status);
    }

    private Map<String, String> readBody(HttpServletRequest req) throws IOException {
        Map<String, String> params = new HashMap<>();
        String body = req.getReader().readLine();
        if (body != null) {
            for (String pair : body.split("&")) {
                String[] parts = pair.split("=");
                if (parts.length == 2) {
                    params.put(parts[0], parts[1]);
                }
            }
        }
        return params;
    }
}
