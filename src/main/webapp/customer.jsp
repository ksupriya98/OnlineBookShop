<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="purchase" method="post">
    Book ID: <input type="number" name="bookId"><br>
    Quantity (max 2): <input type="number" name="quantity"><br>
    <input type="submit" value="Buy">
</form>
</body>
</html>