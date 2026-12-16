package ru.itis.marketplace.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.marketplace.model.Order;
import ru.itis.marketplace.service.OrderService;
import ru.itis.marketplace.util.Web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class OrderServlet extends HttpServlet {
    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Order> orders = orderService.getAll();
        if (Web.mode(req) == Web.Mode.HTML) {
            req.setAttribute("orders", orders);
            Web.forward(req, resp, "orders.jsp");
            return;
        }
        PrintWriter out = Web.text(req, resp, HttpServletResponse.SC_OK);
        if (orders.isEmpty()) {
            out.println("Заказов пока нет");
        }
        for (Order order : orders) {
            out.println(order);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Order order = orderService.create(Web.cart(req));
        Web.Mode mode = Web.mode(req);
        if (order == null) {
            if (mode == Web.Mode.HTML) {
                Web.flash(req, "Корзина пуста — заказ не оформлен");
                Web.redirect(req, resp, "/api/orders");
            } else {
                Web.error(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Ошибка: корзина пуста");
            }
            return;
        }
        switch (mode) {
            case AJAX:
                Web.json(req, resp, HttpServletResponse.SC_CREATED, "{\"number\":" + order.getNumber()
                        + ",\"order\":" + Web.quote(order.toString()) + "}");
                break;
            case HTML:
                req.getSession().setAttribute("lastOrder", order);
                Web.flash(req, "Заказ №" + order.getNumber() + " оформлен");
                Web.redirect(req, resp, "/api/orders");
                break;
            default:
                Web.text(req, resp, HttpServletResponse.SC_CREATED).println("Оформлен " + order);
        }
    }
}
