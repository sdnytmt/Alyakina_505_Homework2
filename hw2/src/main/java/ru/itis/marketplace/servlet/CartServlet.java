package ru.itis.marketplace.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.itis.marketplace.service.CartService;
import ru.itis.marketplace.service.ProductService;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/api/cart")
public class CartServlet extends HttpServlet {
    private static final Logger log = LoggerFactory.getLogger(CartServlet.class);

    private CartService cartService = new CartService();
    private ProductService productService = new ProductService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        log.info("GET /api/cart");

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        List<Integer> productIds = cartService.getAll();
        if (productIds.isEmpty()) {
            out.println("Корзина пуста");
            return;
        }
        for (Integer id : productIds) {
            out.println(id + ". " + productService.getById(id));
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String productIdParam = req.getParameter("productId");
        log.info("POST /api/cart, productId={}", productIdParam);

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (productIdParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: укажите productId");
            return;
        }
        int productId = Integer.parseInt(productIdParam);
        String product = productService.getById(productId);
        if (product == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Товар с id " + productId + " не найден");
            return;
        }
        cartService.add(productId);
        resp.setStatus(HttpServletResponse.SC_CREATED);
        out.println("Товар " + product + " добавлен в корзину");
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String productIdParam = req.getParameter("productId");
        log.info("DELETE /api/cart, productId={}", productIdParam);

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (productIdParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: укажите productId");
            return;
        }
        int productId = Integer.parseInt(productIdParam);
        if (!cartService.remove(productId)) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Товара с id " + productId + " нет в корзине");
            return;
        }
        out.println("Товар с id " + productId + " удален из корзины");
    }
}
