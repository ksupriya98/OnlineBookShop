<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Customer – Online Book Shop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="site-header">
    <div class="brand">Online Book Shop</div>
    <nav>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/admin">Admin</a>
    </nav>
</header>

<main class="container">
    <h1>Purchase Books</h1>
    <p class="hint">Maximum <strong>2 books</strong> per order.</p>

    <c:if test="${not empty errorMsg}">
        <div class="alert alert-error">${errorMsg}</div>
    </c:if>

    <section class="card">
        <h2>Available books</h2>
        <table>
            <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Author</th>
                <th>Copies</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="book" items="${books}">
                <tr>
                    <td>${book.id}</td>
                    <td>${book.name}</td>
                    <td>${book.author}</td>
                    <td>${book.copies}</td>
                </tr>
            </c:forEach>
            <c:if test="${empty books}">
                <tr class="empty-row">
                    <td colspan="4">No books in stock. Ask admin to add books.</td>
                </tr>
            </c:if>
            </tbody>
        </table>
    </section>

    <section class="card">
        <h2>Place order</h2>
        <form action="${pageContext.request.contextPath}/purchase" method="post" class="form-grid">
            <div class="form-group">
                <label for="bookId">Book ID</label>
                <input type="number" id="bookId" name="bookId" min="1" required>
            </div>
            <div class="form-group">
                <label for="quantity">Quantity (max 2)</label>
                <input type="number" id="quantity" name="quantity" min="1" max="2" required>
            </div>
            <button type="submit" class="btn">Buy</button>
        </form>
    </section>
</main>
</body>
</html>
