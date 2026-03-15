<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%>

<%
if(session.getAttribute("user")==null){
	response.sendRedirect("login.jsp");
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
</head>

<body>

<h1>Welcome User</h1>

<a href="ViewProducts">View Products</a>
<br><br>

<a href="Logout">Logout</a>

</body>
</html>