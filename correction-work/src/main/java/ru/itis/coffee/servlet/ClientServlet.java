package ru.itis.coffee.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.coffee.model.Client;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/clients")
public class ClientServlet extends HttpServlet {
    private Map<Integer, Client> clients = new HashMap<>();
    private int nextId = 1;

    @Override
    public void init() {
        clients.put(nextId++, new Client("Даша", "88005553535"));
        clients.put(nextId++, new Client("Камиль", "89990001122"));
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
        for (Integer id : clients.keySet()) {
            Client client = clients.get(id);
            out.println(id + ". " + client.getName() + ", телефон: " + client.getPhone());
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String name = req.getParameter("name");
        String phone = req.getParameter("phone");

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (name == null || phone == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: нужны параметры name и phone");
            return;
        }
        clients.put(nextId++, new Client(name, phone));
        resp.setStatus(HttpServletResponse.SC_CREATED);
        out.println("Клиент " + name + " добавлен");
    }

    @Override
    protected void doPut(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String id = req.getParameter("id");
        String name = req.getParameter("name");
        String phone = req.getParameter("phone");

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (id == null || name == null || phone == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: нужны параметры id, name и phone");
            return;
        }
        if (!clients.containsKey(Integer.parseInt(id))) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Клиент с id " + id + " не найден");
            return;
        }
        clients.put(Integer.parseInt(id), new Client(name, phone));
        out.println("Клиент " + id + " заменен");
    }

    @Override
    protected void doPatch(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String id = req.getParameter("id");
        String phone = req.getParameter("phone");

        resp.setContentType("text/plain;charset=UTF-8");
        PrintWriter out = resp.getWriter();
        if (id == null || phone == null) {
            resp.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            out.println("Ошибка: нужны параметры id и phone");
            return;
        }
        Client client = clients.get(Integer.parseInt(id));
        if (client == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Клиент с id " + id + " не найден");
            return;
        }
        client.setPhone(phone);
        out.println("Телефон клиента " + id + " изменен на " + phone);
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
        if (clients.remove(Integer.parseInt(id)) == null) {
            resp.setStatus(HttpServletResponse.SC_NOT_FOUND);
            out.println("Клиент с id " + id + " не найден");
            return;
        }
        out.println("Клиент " + id + " удален");
    }
}
