<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8"
         import="java.util.Collection, ru.itis.marketplace.model.Review" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <title>Отзывы</title>
    <%@ include file="fragments/head.jspf" %>
</head>
<body>
<%@ include file="fragments/nav.jspf" %>
<main>
    <h1>Отзывы</h1>
    <%@ include file="fragments/flash-jstl.jspf" %>

    <%
        @SuppressWarnings("unchecked")
        Collection<Review> reviewList = (Collection<Review>) request.getAttribute("reviews");
        int total = reviewList.size();
        boolean moderator = Boolean.TRUE.equals(session.getAttribute("moderator"));
    %>
    <p>
        Всего отзывов: <b><%= total %></b>
        <% if (moderator) { %>
        <span class="badge">Режим модератора</span>
        <a href="${pageContext.request.contextPath}/logout">Выйти</a>
        <% } else { %>
        <span class="muted">· <a href="${pageContext.request.contextPath}/login">войти как модератор</a></span>
        <% } %>
    </p>

    <c:forEach var="r" items="${reviews}">
        <div class="card" id="review-${r.id}">
            <b>Товар ${r.productId}</b> · отзыв №${r.id}
            <p><c:out value="${r.text}"/></p>
            <% if (moderator) { %>
            <form method="post" action="${pageContext.request.contextPath}/api/reviews">
                <input type="hidden" name="_method" value="DELETE">
                <input type="hidden" name="id" value="${r.id}">
                <button type="submit" class="danger">Удалить</button>
            </form>
            <% } %>
        </div>
    </c:forEach>
    <c:if test="${empty reviews}">
        <p class="muted">Отзывов пока нет</p>
    </c:if>

    <div class="card">
        <h2 style="margin-top:0">Новый отзыв</h2>
        <form method="post" action="${pageContext.request.contextPath}/api/reviews">
            <label for="productId">Товар</label>
            <select id="productId" name="productId">
                <c:forEach var="p" items="${products}">
                    <option value="${p.key}"><c:out value="${p.value}"/></option>
                </c:forEach>
            </select>
            <label for="text">Текст</label>
            <textarea id="text" name="text" rows="3" cols="50" required></textarea>
            <p><button type="submit">Отправить</button></p>
        </form>
    </div>
</main>
</body>
</html>
