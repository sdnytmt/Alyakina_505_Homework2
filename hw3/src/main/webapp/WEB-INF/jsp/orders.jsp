<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"
         import="java.util.List, ru.itis.marketplace.model.Order, ru.itis.marketplace.util.Web" %>

<!DOCTYPE html>
<html lang="ru">
<head>
    <title>Заказы</title>
    <%@ include file="fragments/head.jspf" %>
</head>
<body>
<%@ include file="fragments/nav.jspf" %>
<main>
    <h1>История заказов</h1>
    <%@ include file="fragments/flash-scriptlet.jspf" %>

    <%
        @SuppressWarnings("unchecked")
        List<Order> orders = (List<Order>) request.getAttribute("orders");
        // заказ, оформленный обычной формой, сервлет положил в сессию
        Order lastOrder = (Order) session.getAttribute("lastOrder");
        if (lastOrder != null) {
    %>
    <div class="card">Ваш последний заказ: <b><%= Web.esc(lastOrder.toString()) %></b></div>
    <% } %>

    <% if (orders.isEmpty()) { %>
    <p class="muted">Заказов пока нет</p>
    <% } else { %>
    <ul class="plain">
        <% for (Order order : orders) { %>
        <li><%= Web.esc(order.toString()) %></li>
        <% } %>
    </ul>
    <% } %>

    <h2>Оформить заказ из корзины</h2>
    <p>
        <button type="button" id="orderBtn">Оформить заказ (JavaScript)</button>
    </p>
    <form method="post" action="<%= request.getContextPath() %>/api/orders">
        <button type="submit" class="light">Оформить обычной формой (без JS)</button>
    </form>
</main>

<script>
    document.getElementById('orderBtn').addEventListener('click', function () {
        fetch('<%= request.getContextPath() %>/api/orders', {
            method: 'POST',
            headers: {'X-Requested-With': 'XMLHttpRequest'}
        })
            .then(function (res) {
                return res.json().then(function (data) { return {ok: res.ok, data: data}; });
            })
            .then(function (r) {
                if (r.ok) {
                    alert('Заказ №' + r.data.number + ' оформлен');
                    location.reload();
                } else {
                    alert(r.data.error);
                }
            });
    });
</script>
</body>
</html>
