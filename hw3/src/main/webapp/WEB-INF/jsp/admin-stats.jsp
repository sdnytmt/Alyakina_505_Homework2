<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <title>Статистика</title>
    <%@ include file="fragments/head.jspf" %>
</head>
<body>
<%@ include file="fragments/nav.jspf" %>
<main>
    <h1>Админ-статистика</h1>
    <%@ include file="fragments/flash-jstl.jspf" %>

    <div class="stats">
        <div class="card">Пользователей<div class="num" id="users"><c:out value="${users}"/></div></div>
        <div class="card">Товаров<div class="num" id="products"><c:out value="${products}"/></div></div>
        <div class="card">Заказов<div class="num" id="orders"><c:out value="${orders}"/></div></div>
        <div class="card">Отзывов<div class="num" id="reviews"><c:out value="${reviews}"/></div></div>
    </div>
    <p class="muted">Обновляется каждые 5 секунд · последнее обновление: <span id="updated">—</span></p>
    <a class="btn" href="${pageContext.request.contextPath}/logout">Выйти</a>
</main>

<script>
    const API = '${pageContext.request.contextPath}/api/admin/stats';
    const INTERVAL_MS = 5000;

    function refresh() {
        fetch(API, {headers: {'X-Requested-With': 'XMLHttpRequest'}})
            .then(function (res) {
                if (res.status === 401) {          // сессия истекла
                    location.href = '${pageContext.request.contextPath}/login';
                    return null;
                }
                return res.json();
            })
            .then(function (data) {
                if (!data) return;
                ['users', 'products', 'orders', 'reviews'].forEach(function (key) {
                    document.getElementById(key).textContent = data[key];
                });
                document.getElementById('updated').textContent = new Date().toLocaleTimeString();
            })
            .catch(function (e) { console.error(e); });
    }

    setInterval(refresh, INTERVAL_MS);
</script>
</body>
</html>
