<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <title>Профиль: <c:out value="${user.name}"/></title>
    <%@ include file="fragments/head.jspf" %>
</head>
<body>
<%@ include file="fragments/nav.jspf" %>
<main>
    <h1>Профиль покупателя</h1>
    <%@ include file="fragments/flash-jstl.jspf" %>

    <div class="card">
        <p><b>ID:</b> <c:out value="${userId}"/></p>
        <p><b>Имя:</b> <c:out value="${user.name}"/></p>
        <p><b>Email:</b> <c:out value="${user.email}"/></p>
        <p><b>Статус:</b>
            <c:choose>
                <c:when test="${user.status == 'active'}">
                    <span class="status-active">active</span>
                </c:when>
                <c:when test="${user.status == 'blocked'}">
                    <span class="status-blocked">blocked</span>
                </c:when>
                <c:otherwise>
                    <span><c:out value="${user.status}"/></span>
                </c:otherwise>
            </c:choose>
        </p>
    </div>

    <div class="card">
        <h2 style="margin-top:0">Обновить профиль (PUT)</h2>
        <form method="post" action="${pageContext.request.contextPath}/api/users?id=${userId}">
            <input type="hidden" name="_method" value="PUT">
            <label for="name">Имя</label>
            <input id="name" name="name" value="<c:out value='${user.name}'/>" required>
            <label for="email">Email</label>
            <input id="email" name="email" type="email" value="<c:out value='${user.email}'/>" required>
            <p><button type="submit">Сохранить</button></p>
        </form>
    </div>

    <div class="card">
        <h2 style="margin-top:0">Сменить статус (PATCH)</h2>
        <form method="post" action="${pageContext.request.contextPath}/api/users?id=${userId}">
            <input type="hidden" name="_method" value="PATCH">
            <select name="status">
                <option value="active" ${user.status == 'active' ? 'selected' : ''}>active</option>
                <option value="blocked" ${user.status == 'blocked' ? 'selected' : ''}>blocked</option>
            </select>
            <button type="submit">Изменить</button>
        </form>
    </div>
</main>
</body>
</html>
