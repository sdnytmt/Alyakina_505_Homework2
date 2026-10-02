package ru.itis.marketplace.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.itis.marketplace.service.ProductService;
import ru.itis.marketplace.service.UserService;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/api/admin/stats")
public class AdminStatServlet extends HttpServlet {
    private static final Logger log = LoggerFactory.getLogger(AdminStatServlet.class);
    private static final String ADMIN_TOKEN = "super-secret-key";

    private UserService userService = new UserService();
    private ProductService productService = new ProductService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String token = req.getHeader("Admin-Token");
        log.info("GET /api/admin/stats");

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (!ADMIN_TOKEN.equals(token)) {
            log.warn("Неверный или пустой Admin-Token");
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            out.println("Ошибка: нет доступа, нужен заголовок Admin-Token");
            return;
        }
        out.println("Пользователей: " + userService.count());
        out.println("Товаров: " + productService.count());
    }
}
