<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Login - Digital Child Registration</title>
    <link rel="stylesheet" href="/assets/style.css">
</head>
<body>
<div class="login-container">
    <h2>Login</h2>
    <form method="post" action="/login">
        <label for="username">Username:</label>
        <input type="text" id="username" name="username" required>
        <label for="password">Password:</label>
        <input type="password" id="password" name="password" required>
        <button type="submit">Login</button>
    </form>
    <div class="error">
        <% if(request.getAttribute("error") != null) { %>
            <span><%= request.getAttribute("error") %></span>
        <% } %>
    </div>
</div>
</body>
</html>
