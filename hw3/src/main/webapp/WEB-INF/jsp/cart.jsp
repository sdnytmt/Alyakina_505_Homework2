<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <title>Корзина</title>
    <%@ include file="fragments/head.jspf" %>
</head>
<body>
<%@ include file="fragments/nav.jspf" %>
<main>
    <h1>Корзина</h1>
    <%@ include file="fragments/flash-jstl.jspf" %>

    <h2>Товары</h2>
    <ul class="plain">
        <c:forEach var="p" items="${products}">
            <li>
                <span><c:out value="${p.key}"/>. <c:out value="${p.value}"/></span>
                <button type="button" class="js-add" data-id="${p.key}">В корзину</button>
            </li>
        </c:forEach>
    </ul>

    <h2>В корзине: <span id="count">${items.size()}</span></h2>
    <p id="empty" class="muted" ${empty items ? '' : 'hidden'}>Корзина пуста</p>
    <ul class="plain" id="cart">
        <c:forEach var="item" items="${items}">
            <li>
                <span><c:out value="${item.id}"/>. <c:out value="${item.name}"/></span>
                <button type="button" class="danger js-remove" data-id="${item.id}">Убрать</button>
            </li>
        </c:forEach>
    </ul>
    <p>
        <button type="button" id="order">Оформить заказ</button>
    </p>
    <p id="msg" class="muted"></p>
</main>

<script>
    const API = '${pageContext.request.contextPath}/api/cart';
    const cartEl = document.getElementById('cart');
    const countEl = document.getElementById('count');
    const emptyEl = document.getElementById('empty');
    const msgEl = document.getElementById('msg');

    async function request(method, url, body) {
        const res = await fetch(url, {
            method: method,
            headers: {
                'X-Requested-With': 'XMLHttpRequest',
                'Content-Type': 'application/x-www-form-urlencoded'
            },
            body: body
        });
        const data = await res.json();
        if (!res.ok) {
            throw new Error(data.error || 'Ошибка ' + res.status);
        }
        return data;
    }

    function render(items) {
        cartEl.innerHTML = '';
        items.forEach(function (item) {
            const li = document.createElement('li');
            const span = document.createElement('span');
            span.textContent = item.id + '. ' + item.name;
            const btn = document.createElement('button');
            btn.type = 'button';
            btn.className = 'danger js-remove';
            btn.dataset.id = item.id;
            btn.textContent = 'Убрать';
            li.appendChild(span);
            li.appendChild(btn);
            cartEl.appendChild(li);
        });
        countEl.textContent = items.length;
        emptyEl.hidden = items.length > 0;
    }

    function fail(e) {
        msgEl.textContent = e.message;
    }

    document.addEventListener('click', function (event) {
        const target = event.target;
        if (target.classList.contains('js-add')) {
            request('POST', API, 'productId=' + encodeURIComponent(target.dataset.id))
                .then(function (data) { msgEl.textContent = ''; render(data.items); })
                .catch(fail);
        } else if (target.classList.contains('js-remove')) {
            request('DELETE', API + '?productId=' + encodeURIComponent(target.dataset.id))
                .then(function (data) { msgEl.textContent = ''; render(data.items); })
                .catch(fail);
        }
    });

    document.getElementById('order').addEventListener('click', function () {
        request('POST', '${pageContext.request.contextPath}/api/orders')
            .then(function (data) {
                alert('Заказ №' + data.number + ' оформлен');
                render([]);
            })
            .catch(fail);
    });
</script>
</body>
</html>
