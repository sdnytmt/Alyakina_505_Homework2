package ru.itis.marketplace.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.marketplace.service.OrderService;
import ru.itis.marketplace.service.ProductService;
import ru.itis.marketplace.service.ReviewService;
import ru.itis.marketplace.service.UserService;
import ru.itis.marketplace.util.Web;

import java.io.IOException;
import java.io.PrintWriter;

public class AdminStatServlet extends HttpServlet {
    private final UserService userService = new UserService();
    private final ProductService productService = new ProductService();
    private final OrderService orderService = new OrderService();
    private final ReviewService reviewService = new ReviewService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Web.Mode mode = Web.mode(req);
        // авторизация по сессии вместо админ токена
        if (!Web.isAdmin(req)) {
            if (mode == Web.Mode.AJAX) {
                Web.json(req, resp, HttpServletResponse.SC_UNAUTHORIZED, "{\"error\":\"нужен вход\"}");
            } else {
                Web.redirect(req, resp, "/login");
            }
            return;
        }
        int users = userService.count();
        int products = productService.count();
        int orders = orderService.count();
        int reviews = reviewService.count();
        switch (mode) {
            case AJAX:
                Web.json(req, resp, HttpServletResponse.SC_OK, "{\"users\":" + users + ",\"products\":" + products
                        + ",\"orders\":" + orders + ",\"reviews\":" + reviews + "}");
                break;
            case HTML:
                req.setAttribute("users", users);
                req.setAttribute("products", products);
                req.setAttribute("orders", orders);
                req.setAttribute("reviews", reviews);
                Web.forward(req, resp, "admin-stats.jsp");
                break;
            default:
                PrintWriter out = Web.text(req, resp, HttpServletResponse.SC_OK);
                out.println("Пользователей: " + users);
                out.println("Товаров: " + products);
                out.println("Заказов: " + orders);
                out.println("Отзывов: " + reviews);
        }
    }
}
