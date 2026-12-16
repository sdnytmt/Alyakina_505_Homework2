package ru.itis.marketplace.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.marketplace.service.ProductService;
import ru.itis.marketplace.util.Web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Map;

public class ProductServlet extends HttpServlet {
    private final ProductService productService = new ProductService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Map<Integer, String> products = productService.getAll();
        if (Web.mode(req) == Web.Mode.HTML) {
            req.setAttribute("products", products);
            Web.forward(req, resp, "products.jsp");
            return;
        }
        PrintWriter out = Web.text(req, resp, HttpServletResponse.SC_OK);
        for (Integer id : products.keySet()) {
            out.println(id + ". " + products.get(id));
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            Web.error(req, resp, HttpServletResponse.SC_BAD_REQUEST,
                    "Ошибка: укажите название товара в параметре name");
            return;
        }
        productService.add(name.trim());
        Web.flash(req, "Товар «" + name.trim() + "» добавлен");
        //на гет
        Web.redirect(req, resp, "/api/products");
    }
}
