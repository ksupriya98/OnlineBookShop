<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Purchase Successful</title>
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
    <div class="alert alert-success">Purchase successful!</div>

    <section class="card">
        <h2>Receipt</h2>
        <dl class="receipt">
            <dt>Book</dt>
            <dd>${bookName}</dd>
            <dt>Quantity</dt>
            <dd>${quantity}</dd>
            <dt>Date &amp; time</dt>
            <dd>${purchaseDate}</dd>
            <dt>Remaining library copies</dt>
            <dd>${remainingCopies}</dd>
        </dl>
        <div class="actions">
            <a class="btn" href="${pageContext.request.contextPath}/customer">Buy more</a>
            <a class="btn btn-secondary" href="${pageContext.request.contextPath}/">Home</a>
        </div>
    </section>
</main>
</body>
</html>
