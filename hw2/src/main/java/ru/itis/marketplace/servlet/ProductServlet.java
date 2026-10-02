package ru.itis.marketplace.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.itis.marketplace.service.ProductService;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

@WebServlet("/api/products")
public class ProductServlet extends HttpServlet {
    private static final Logger log = LoggerFactory.getLogger(ProductServlet.class);

    private ProductService productService = new ProductService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        log.info("GET /api/products");

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        Map<Integer, String> products = productService.getAll();
        for (Integer id : products.keySet()) {
            out.println(id + ". " + products.get(id));
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name = req.getParameter("name");
        log.info("POST /api/products, name={}", name);

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (name == null || name.isEmpty()) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: укажите название товара в параметре name");
            return;
        }
        productService.add(name);
        resp.setStatus(HttpServletResponse.SC_CREATED);
        out.println("Товар " + name + " добавлен");
    }
}
