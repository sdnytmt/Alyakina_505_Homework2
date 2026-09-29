package ru.itis.coffee.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.coffee.model.Drink;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/drinks")
public class DrinkServlet extends HttpServlet {
    private Map<Integer, Drink> drinks = new HashMap<>();
    private int nextId = 1;

    @Override
    public void init() {
        drinks.put(nextId++, new Drink("балерина капучина", 250));
        drinks.put(nextId++, new Drink("капучина ассасина", 300));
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
        for (Integer id : drinks.keySet()) {
            Drink drink = drinks.get(id);
            out.println(id + ". " + drink.getName() + ", цена: " + drink.getPrice());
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
        drinks.put(nextId++, new Drink(name, Integer.parseInt(price)));
        resp.setStatus(HttpServletResponse.SC_CREATED);
        out.println("Напиток " + name + " добавлен");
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
        if (!drinks.containsKey(Integer.parseInt(id))) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Напиток с id " + id + " не найден");
            return;
        }
        drinks.put(Integer.parseInt(id), new Drink(name, Integer.parseInt(price)));
        out.println("Напиток " + id + " заменен");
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
        Drink drink = drinks.get(Integer.parseInt(id));
        if (drink == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Напиток с id " + id + " не найден");
            return;
        }
        drink.setPrice(Integer.parseInt(price));
        out.println("Цена напитка " + id + " изменена на " + price);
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
        if (drinks.remove(Integer.parseInt(id)) == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Напиток с id " + id + " не найден");
            return;
        }
        out.println("Напиток " + id + " удален");
    }
}
