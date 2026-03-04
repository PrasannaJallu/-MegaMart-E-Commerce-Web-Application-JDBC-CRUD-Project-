<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>


<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home - MegaMart</title>
</head>
<body>

	<h1>Home Page</h1>
	<%
	if (session.getAttribute("email") == null) {
		response.sendRedirect("login.jsp");
		return;
	}

	String userEmail = (String) session.getAttribute("email");
	%>


	<p>
		Welcome,
		<%=userEmail%>
	</p>

<a href="Logout">Logout</a>



</body>
</html>