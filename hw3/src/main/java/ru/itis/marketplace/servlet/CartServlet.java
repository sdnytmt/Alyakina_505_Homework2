package ru.itis.marketplace.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.marketplace.model.CartItem;
import ru.itis.marketplace.service.CartService;
import ru.itis.marketplace.service.ProductService;
import ru.itis.marketplace.util.Web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class CartServlet extends HttpServlet {
    private final CartService cartService = new CartService();
    private final ProductService productService = new ProductService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Integer> cart = Web.cart(req);          // корзина из сессии
        List<CartItem> items = cartService.getItems(cart);
        switch (Web.mode(req)) {
            case AJAX:
                Web.json(req, resp, HttpServletResponse.SC_OK, itemsJson(items));
                break;
            case HTML:
                req.setAttribute("items", items);
                req.setAttribute("products", productService.getAll());
                Web.forward(req, resp, "cart.jsp");
                break;
            default:
                PrintWriter out = Web.text(req, resp, HttpServletResponse.SC_OK);
                if (items.isEmpty()) {
                    out.println("Корзина пуста");
                }
                for (CartItem item : items) {
                    out.println(item.getId() + ". " + item.getName());
                }
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String productIdParam = req.getParameter("productId");
        if (productIdParam == null) {
            Web.error(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Ошибка: укажите productId");
            return;
        }
        Integer productId = Web.parseInt(productIdParam);
        if (productId == null) {
            Web.error(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Ошибка: productId должен быть числом");
            return;
        }
        String product = productService.getById(productId);
        if (product == null) {
            Web.error(req, resp, HttpServletResponse.SC_NOT_FOUND, "Товар с id " + productId + " не найден");
            return;
        }
        List<Integer> cart = Web.cart(req);
        cartService.add(cart, productId);
        switch (Web.mode(req)) {
            case AJAX:
                Web.json(req, resp, HttpServletResponse.SC_CREATED, itemsJson(cartService.getItems(cart)));
                break;
            case HTML:
                Web.flash(req, "Товар «" + product + "» добавлен в корзину");
                Web.redirect(req, resp, "/api/cart");
                break;
            default:
                Web.text(req, resp, HttpServletResponse.SC_CREATED).println("Товар " + product + " добавлен в корзину");
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String productIdParam = req.getParameter("productId");
        if (productIdParam == null) {
            Web.error(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Ошибка: укажите productId");
            return;
        }
        Integer productId = Web.parseInt(productIdParam);
        if (productId == null) {
            Web.error(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Ошибка: productId должен быть числом");
            return;
        }
        List<Integer> cart = Web.cart(req);
        if (!cartService.remove(cart, productId)) {
            Web.error(req, resp, HttpServletResponse.SC_NOT_FOUND, "Товара с id " + productId + " нет в корзине");
            return;
        }
        if (Web.mode(req) == Web.Mode.AJAX) {
            Web.json(req, resp, HttpServletResponse.SC_OK, itemsJson(cartService.getItems(cart)));
        } else {
            Web.text(req, resp, HttpServletResponse.SC_OK).println("Товар с id " + productId + " удален из корзины");
        }
    }

    private String itemsJson(List<CartItem> items) {
        StringBuilder sb = new StringBuilder("{\"items\":[");
        for (int i = 0; i < items.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append("{\"id\":").append(items.get(i).getId())
                    .append(",\"name\":").append(Web.quote(items.get(i).getName())).append('}');
        }
        return sb.append("]}").toString();
    }
}
