<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <title>Вход</title>
    <%@ include file="fragments/head.jspf" %>
</head>
<body>
<%@ include file="fragments/nav.jspf" %>
<main>
    <h1>Вход</h1>
    <%@ include file="fragments/flash-jstl.jspf" %>
    <c:if test="${not empty error}">
        <div class="error"><c:out value="${error}"/></div>
    </c:if>
    <div class="card">
        <form method="post" action="${pageContext.request.contextPath}/login">
            <label for="login">Логин</label>
            <input id="login" name="login" required>
            <label for="password">Пароль</label>
            <input id="password" name="password" type="password" required>
            <p><button type="submit">Войти</button></p>
        </form>
    </div>
</main>
</body>
</html>
