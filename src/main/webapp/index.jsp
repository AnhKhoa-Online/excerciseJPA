<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Join our email list</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/styles/main.css">
</head>
<body>
<main class="page">
    <h1>Join our email list</h1>
    <p>To join our email list, enter your name and email address below.</p>

    <c:if test="${not empty message}">
        <p class="message"><i><c:out value="${message}" /></i></p>
    </c:if>

    <form action="${pageContext.request.contextPath}/emailList" method="post">
        <input type="hidden" name="action" value="add">

        <label for="email">Email:</label>
        <input id="email" type="email" name="email"
               value="${user.email}" required>

        <label for="firstName">First Name:</label>
        <input id="firstName" type="text" name="firstName"
               value="${user.firstName}" required>

        <label for="lastName">Last Name:</label>
        <input id="lastName" type="text" name="lastName"
               value="${user.lastName}" required>

        <span></span>
        <button type="submit">Join Now</button>
    </form>
</main>
</body>
</html>