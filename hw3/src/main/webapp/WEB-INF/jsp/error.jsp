<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="ru">
<head>
    <title>Ошибка <c:out value="${errorCode}"/></title>
    <%@ include file="fragments/head.jspf" %>
</head>
<body>
<%@ include file="fragments/nav.jspf" %>
<main>
    <h1>Ошибка <c:out value="${errorCode}"/></h1>
    <div class="error"><c:out value="${errorMessage}"/></div>
    <a class="btn" href="${pageContext.request.contextPath}/api/products">На главную</a>
</main>
</body>
</html>
