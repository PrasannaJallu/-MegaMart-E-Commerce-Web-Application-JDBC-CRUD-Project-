<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2 class="title">LOGIN PAGE</h2>

    <form method="post" action="Login">

        <label>Email</label>
        <input type="text" name="email" class="form-control mb-3"
               placeholder="Enter Email" required>

        <label>Password</label>
        <input type="password" name="password" class="form-control mb-4"
               placeholder="Enter Password" required>

        <button type="submit" class="btn btn-login">LOGIN</button>

    </form>

    <p class="text-center mt-3">
        New User?  
        <a href="index.jsp" class="register-link">Register Here</a>
    </p></body>
</html>