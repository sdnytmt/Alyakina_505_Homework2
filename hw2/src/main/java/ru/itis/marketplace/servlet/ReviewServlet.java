package ru.itis.marketplace.servlet;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import ru.itis.marketplace.service.ReviewService;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/api/reviews")
public class ReviewServlet extends HttpServlet {
    private static final Logger log = LoggerFactory.getLogger(ReviewServlet.class);

    private ReviewService reviewService = new ReviewService();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String productIdParam = req.getParameter("productId");
        String text = req.getParameter("text");
        log.info("POST /api/reviews, productId={}, text={}", productIdParam, text);

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (productIdParam == null || text == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: нужны параметры productId и text");
            return;
        }
        int id = reviewService.add(Integer.parseInt(productIdParam), text);
        resp.setStatus(HttpServletResponse.SC_CREATED);
        out.println("Отзыв сохранен, id = " + id);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String idParam = req.getParameter("id");
        log.info("DELETE /api/reviews, id={}", idParam);

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (idParam == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: укажите id отзыва");
            return;
        }
        int id = Integer.parseInt(idParam);
        if (!reviewService.delete(id)) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Отзыв с id " + id + " не найден");
            return;
        }
        out.println("Отзыв с id " + id + " удален");
    }
}
