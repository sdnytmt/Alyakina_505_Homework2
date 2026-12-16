package ru.itis.marketplace.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.marketplace.model.Review;
import ru.itis.marketplace.service.ProductService;
import ru.itis.marketplace.service.ReviewService;
import ru.itis.marketplace.util.Web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Collection;

public class ReviewServlet extends HttpServlet {
    private final ReviewService reviewService = new ReviewService();
    private final ProductService productService = new ProductService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Collection<Review> reviews = reviewService.getAll();
        if (Web.mode(req) == Web.Mode.HTML) {
            req.setAttribute("reviews", reviews);
            req.setAttribute("products", productService.getAll());
            Web.forward(req, resp, "reviews.jsp");
            return;
        }
        PrintWriter out = Web.text(req, resp, HttpServletResponse.SC_OK);
        if (reviews.isEmpty()) {
            out.println("Отзывов пока нет");
        }
        for (Review review : reviews) {
            out.println(review);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // не умеет делет
        if ("DELETE".equalsIgnoreCase(req.getParameter("_method"))) {
            deleteReview(req, resp);
            return;
        }
        String productIdParam = req.getParameter("productId");
        String text = req.getParameter("text");
        Integer productId = Web.parseInt(productIdParam);
        if (productId == null || text == null || text.trim().isEmpty()) {
            Web.error(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Ошибка: нужны параметры productId и text");
            return;
        }
        int id = reviewService.add(productId, text.trim());
        if (Web.mode(req) == Web.Mode.HTML) {
            Web.flash(req, "Отзыв добавлен");
            Web.redirect(req, resp, "/api/reviews#review-" + id);
        } else {
            Web.text(req, resp, HttpServletResponse.SC_CREATED).println("Отзыв сохранен, id = " + id);
        }
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        deleteReview(req, resp);
    }

    private void deleteReview(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (!Web.isModerator(req)) {
            if (Web.mode(req) == Web.Mode.HTML) {
                Web.flash(req, "Удалять отзывы может только модератор — войдите");
                Web.redirect(req, resp, "/login");   // закрытое действие без прав — REDIRECT на вход
            } else {
                Web.error(req, resp, HttpServletResponse.SC_FORBIDDEN, "Ошибка 403: удалять отзывы может только модератор");
            }
            return;
        }
        Integer id = Web.parseInt(req.getParameter("id"));
        if (id == null) {
            Web.error(req, resp, HttpServletResponse.SC_BAD_REQUEST, "Ошибка: укажите id отзыва");
            return;
        }
        if (!reviewService.delete(id)) {
            Web.error(req, resp, HttpServletResponse.SC_NOT_FOUND, "Отзыв с id " + id + " не найден");
            return;
        }
        if (Web.mode(req) == Web.Mode.HTML) {
            Web.flash(req, "Отзыв " + id + " удалён");
            Web.redirect(req, resp, "/api/reviews");
        } else {
            Web.text(req, resp, HttpServletResponse.SC_OK).println("Отзыв с id " + id + " удален");
        }
    }
}
