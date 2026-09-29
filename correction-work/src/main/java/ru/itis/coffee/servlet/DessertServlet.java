package ru.itis.coffee.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.coffee.model.Dessert;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/desserts")
public class DessertServlet extends HttpServlet {
    private Map<Integer, Dessert> desserts = new HashMap<>();
    private int nextId = 1;

    @Override
    public void init() {
        desserts.put(nextId++, new Dessert("круассан", 150));
        desserts.put(nextId++, new Dessert("чизкейк", 280));
    }

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        if ("PATCH".equalsIgnoreCase(req.getMethod())) {
            doPatch(req, resp);
        } else {
            super.service(req, resp);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        for (Integer id : desserts.keySet()) {
            Dessert dessert = desserts.get(id);
            out.println(id + ". " + dessert.getName() + ", цена: " + dessert.getPrice());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name = req.getParameter("name");
        String price = req.getParameter("price");

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (name == null || price == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: нужны параметры name и price");
            return;
        }
        desserts.put(nextId++, new Dessert(name, Integer.parseInt(price)));
        resp.setStatus(HttpServletResponse.SC_CREATED);
        out.println("Десерт " + name + " добавлен");
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String price = req.getParameter("price");

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (id == null || name == null || price == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: нужны параметры id, name и price");
            return;
        }
        if (!desserts.containsKey(Integer.parseInt(id))) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Десерт с id " + id + " не найден");
            return;
        }
        desserts.put(Integer.parseInt(id), new Dessert(name, Integer.parseInt(price)));
        out.println("Десерт " + id + " заменен");
    }

    @Override
    protected void doPatch(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String id = req.getParameter("id");
        String price = req.getParameter("price");

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (id == null || price == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: нужны параметры id и price");
            return;
        }
        Dessert dessert = desserts.get(Integer.parseInt(id));
        if (dessert == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Десерт с id " + id + " не найден");
            return;
        }
        dessert.setPrice(Integer.parseInt(price));
        out.println("Цена десерта " + id + " изменена на " + price);
    }

    @Override
    protected void doDelete(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String id = req.getParameter("id");

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (id == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: укажите id");
            return;
        }
        if (desserts.remove(Integer.parseInt(id)) == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Десерт с id " + id + " не найден");
            return;
        }
        out.println("Десерт " + id + " удален");
    }
}
