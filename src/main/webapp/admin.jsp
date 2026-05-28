<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Admin – Online Book Shop</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<header class="site-header">
    <div class="brand">Online Book Shop</div>
    <nav>
        <a href="${pageContext.request.contextPath}/">Home</a>
        <a href="${pageContext.request.contextPath}/customer">Customer</a>
    </nav>
</header>

<main class="container">
    <h1>Admin Panel</h1>
    <p class="lead">Add books and set library copy counts.</p>

    <p><span class="stat">Total books in catalog: ${totalBooks}</span></p>

    <c:if test="${not empty param.msg}">
        <div class="alert alert-warning">${param.msg}</div>
    </c:if>

    <section class="card">
        <h2>Add a book</h2>
        <form action="${pageContext.request.contextPath}/addBook" method="post" class="form-grid">
            <div class="form-group">
                <label for="name">Book name</label>
                <input type="text" id="name" name="name" required>
            </div>
            <div class="form-group">
                <label for="author">Author</label>
                <input type="text" id="author" name="author" required>
            </div>
            <div class="form-group">
                <label for="copies">Library copies</label>
                <input type="number" id="copies" name="copies" min="0" required>
            </div>
            <button type="submit" class="btn">Add book</button>
        </form>
    </section>

    <section class="card">
        <h2>Book inventory</h2>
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
                    <td colspan="4">No books yet. Add one above.</td>
                </tr>
            </c:if>
            </tbody>
        </table>
    </section>
</main>
</body>
</html>
