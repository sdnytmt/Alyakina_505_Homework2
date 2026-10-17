<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"
         import="java.util.Map, java.util.concurrent.atomic.AtomicInteger, ru.itis.marketplace.util.Web" %>
<%
    private final AtomicInteger views = new AtomicInteger();

    private String row(int number, int id, String name) {
        return "<tr><td>" + number + "</td><td>" + id + "</td><td>" + Web.esc(name) + "</td></tr>";
    }
%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <title>Каталог товаров</title>
    <%@ include file="fragments/head.jspf" %>
</head>
<body>
<%@ include file="fragments/nav.jspf" %>
<main>
    <h1>Каталог товаров</h1>
    <%@ include file="fragments/flash-scriptlet.jspf" %>

    <%
        @SuppressWarnings("unchecked")
        Map<Integer, String> products = (Map<Integer, String>) request.getAttribute("products");
    %>
    <table>
        <tr><th>№</th><th>ID</th><th>Название</th></tr>
        <%
            int number = 1;
            for (Map.Entry<Integer, String> entry : products.entrySet()) {
                out.println(row(number, entry.getKey(), entry.getValue()));
                number++;
            }
        %>
    </table>
    <p class="muted">Всего товаров: <%= products.size() %> · страница открыта раз: <%= views.incrementAndGet() %></p>

    <div class="card">
        <h2 style="margin-top:0">Добавить товар</h2>
        <form method="post" action="<%= request.getContextPath() %>/api/products">
            <label for="name">Название</label>
            <input id="name" name="name" required>
            <button type="submit">Добавить</button>
        </form>
    </div>
</main>
</body>
</html>
