<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="addBook" method="post">
    Book Name: <input type="text" name="name"><br>
    Author: <input type="text" name="author"><br>
    Copies: <input type="number" name="copies"><br>
    <input type="submit" value="Add Book">
</form>
</body>
</html>