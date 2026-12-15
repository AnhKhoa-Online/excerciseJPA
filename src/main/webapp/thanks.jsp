<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Thanks for joining</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/styles/main.css">
</head>
<body>
<main class="page">
    <h1>Thanks for joining our email list</h1>
    <p>Here is the information that you entered:</p>

    <dl class="user-details">
        <dt>Email:</dt>
        <dd><c:out value="${user.email}" /></dd>

        <dt>First Name:</dt>
        <dd><c:out value="${user.firstName}" /></dd>

        <dt>Last Name:</dt>
        <dd><c:out value="${user.lastName}" /></dd>
    </dl>

    <p>Your information has been added to the email list.</p>

    <form action="${pageContext.request.contextPath}/emailList" method="post">
        <input type="hidden" name="action" value="join">
        <button type="submit">Return</button>
    </form>
</main>
</body>
</html>