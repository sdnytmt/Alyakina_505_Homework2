package ru.itis.marketplace.util;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

public final class Web {
    private static final Logger log = LoggerFactory.getLogger(Web.class);

    public enum Mode { AJAX, HTML, TEXT }

    private Web() {
    }

    public static Mode mode(HttpServletRequest req) {
        if ("XMLHttpRequest".equals(req.getHeader("X-Requested-With"))) {
            return Mode.AJAX;
        }
        String accept = req.getHeader("Accept");
        if (accept != null && accept.contains("text/html")) {
            return Mode.HTML;
        }
        return Mode.TEXT;
    }

    public static void forward(HttpServletRequest req, HttpServletResponse resp, String jsp)
            throws ServletException, IOException {
        logResponse(req, "FORWARD -> " + jsp);
        req.getRequestDispatcher("/WEB-INF/jsp/" + jsp).forward(req, resp);
    }

    public static void redirect(HttpServletRequest req, HttpServletResponse resp, String path)
            throws IOException {
        logResponse(req, "REDIRECT -> " + path);
        resp.sendRedirect(req.getContextPath() + path);
    }

    public static PrintWriter text(HttpServletRequest req, HttpServletResponse resp, int status)
            throws IOException {
        logResponse(req, "TEXT " + status);
        resp.setStatus(status);
        resp.setContentType("text/plain;charset=UTF-8");
        return resp.getWriter();
    }

    public static void json(HttpServletRequest req, HttpServletResponse resp, int status, String body)
            throws IOException {
        logResponse(req, "JSON " + status);
        resp.setStatus(status);
        resp.setContentType("application/json;charset=UTF-8");
        resp.getWriter().write(body);
    }

    public static void error(HttpServletRequest req, HttpServletResponse resp, int status, String message)
            throws ServletException, IOException {
        switch (mode(req)) {
            case HTML:
                resp.setStatus(status);
                req.setAttribute("errorCode", status);
                req.setAttribute("errorMessage", message);
                forward(req, resp, "error.jsp");
                break;
            case AJAX:
                json(req, resp, status, "{\"error\":" + quote(message) + "}");
                break;
            default:
                text(req, resp, status).println(message);
        }
    }

    private static void logResponse(HttpServletRequest req, String what) {
        log.info("{} {} session={} -> {}", req.getMethod(), req.getRequestURI(),
                req.getSession(false) != null ? "yes" : "no", what);
    }

    public static void flash(HttpServletRequest req, String message) {
        req.getSession().setAttribute("flash", message);
    }

    @SuppressWarnings("unchecked")
    public static List<Integer> cart(HttpServletRequest req) {
        HttpSession session = req.getSession();
        List<Integer> cart = (List<Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    public static boolean isAdmin(HttpServletRequest req) {
        return hasFlag(req, "admin");
    }

    public static boolean isModerator(HttpServletRequest req) {
        return hasFlag(req, "moderator");
    }

    private static boolean hasFlag(HttpServletRequest req, String name) {
        HttpSession session = req.getSession(false);
        return session != null && Boolean.TRUE.equals(session.getAttribute(name));
    }

    public static Integer parseInt(String value) {
        if (value == null) {
            return null;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static String esc(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }

    public static String quote(String s) {
        StringBuilder sb = new StringBuilder("\"");
        for (char c : (s == null ? "" : s).toCharArray()) {
            switch (c) {
                case '"': sb.append("\\\""); break;
                case '\\': sb.append("\\\\"); break;
                case '\n': sb.append("\\n"); break;
                case '\r': sb.append("\\r"); break;
                case '\t': sb.append("\\t"); break;
                default:
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
            }
        }
        return sb.append('"').toString();
    }
}
