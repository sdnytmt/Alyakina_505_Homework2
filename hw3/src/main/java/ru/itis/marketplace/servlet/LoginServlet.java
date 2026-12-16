package ru.itis.marketplace.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ru.itis.marketplace.service.AuthService;
import ru.itis.marketplace.util.Web;

import java.io.IOException;

// /login и /logout
public class LoginServlet extends HttpServlet {
    private final AuthService authService = new AuthService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (isLogout(req)) {
            logout(req, resp);
        } else if (Web.isAdmin(req)) {
            Web.redirect(req, resp, "/api/admin/stats");
        } else {
            Web.forward(req, resp, "login.jsp");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if (isLogout(req)) {
            logout(req, resp);
            return;
        }
        String login = req.getParameter("login");
        String password = req.getParameter("password");
        boolean admin = authService.isAdmin(login, password);
        boolean moderator = admin || authService.isModerator(login, password);
        if (!moderator) {
            req.setAttribute("error", "Неверный логин или пароль");
            resp.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            Web.forward(req, resp, "login.jsp");
            return;
        }
        if (req.getSession(false) != null) {
            req.changeSessionId();
        }
        HttpSession session = req.getSession();
        session.setAttribute("moderator", true);
        if (admin) {
            session.setAttribute("admin", true);
        }
        Web.flash(req, "Вы вошли как " + login);
        Web.redirect(req, resp, admin ? "/api/admin/stats" : "/api/reviews");
    }

    private boolean isLogout(HttpServletRequest req) {
        return req.getServletPath().equals("/logout");
    }

    private void logout(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        Web.redirect(req, resp, "/login");
    }
}
