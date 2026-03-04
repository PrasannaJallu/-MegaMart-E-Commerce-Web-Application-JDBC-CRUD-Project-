<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h2 class="title">REGISTRATION PAGE</h2>
	<p class="text-center">
        Existing Student?  
        <a href="login.jsp" class="login-link">Login Here</a>
    </p>
	<form method="post" action="Registration">
		<input type="text" name="name" placeholder="Enter Username" required>
		<input type="email" name="email" placeholder="Enter User email" required>
		<input type="password" name="password" placeholder="Enter password" required>
		<input type="tel" name="mobile" placeholder="Enter mobilenumber" required>
		<input type="text" name="address" placeholder="Enter address" required>
		<button type="submit" name="action" value="register" class="btn btn-submit">
            SUBMIT
        </button>
	</form>

</body>
</html>