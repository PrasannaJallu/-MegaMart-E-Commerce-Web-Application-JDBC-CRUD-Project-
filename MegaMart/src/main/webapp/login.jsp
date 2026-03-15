<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login Page</title>
</head>

<body>

<h2>LOGIN PAGE</h2>

<form method="post" action="Login">

Email:
<input type="email" name="email" placeholder="Enter Email" required>
<br><br>

Password:
<input type="password" name="password" placeholder="Enter Password" required>
<br><br>

<button type="submit">LOGIN</button>

</form>

<br>

New User?
<a href="index.jsp">Register Here</a>

</body>
</html>