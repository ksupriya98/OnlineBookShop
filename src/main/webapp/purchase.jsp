<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Purchase Book</title>
</head>
<body>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Purchase Book</title>
</head>
<body>
<h2>Purchase Book</h2>
<form action="purchase" method="post">
    Book ID: 
    <input type="number" name="bookId" required>
    <br><br>
    Quantity (Max 2): 
    <input type="number" name="quantity" min="1" max="2" required>
    <br><br>
	 <input type="submit" value="Buy Book">
</form>

<br>
<%
    String msg = request.getParameter("msg");
    if (msg != null) {
%>
    <p style="color:red;"><%= msg %></p>
<%
    }
%>
</body>
</html>
