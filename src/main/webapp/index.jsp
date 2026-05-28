<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Online Book Shop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="site-header">
    <div class="brand">Online Book Shop</div>
</header>

<main class="container">
    <h1>Welcome</h1>

    <div class="home-links">
        <a href="${pageContext.request.contextPath}/admin">
            Admin panel
            <span>Manage books and library copies</span>
        </a>
        <a href="${pageContext.request.contextPath}/customer">
            Customer purchase
            <span>Buy books (max 2 per order)</span>
        </a>
    </div>
</main>
</body>
</html>
