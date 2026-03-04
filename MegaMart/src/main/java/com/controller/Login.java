package com.controller;

import java.io.IOException;

import com.DAO.UserDAO;
import com.DAO.UserDAOInterface;
import com.model.LoginModel;
import com.model.UserModel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/Login")
public class Login extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		LoginModel lm = new LoginModel();
		lm.setEmail(email);
		lm.setPassword(password);

		UserDAOInterface ud = new UserDAO();

		UserModel user = ud.selectUser(lm);

		if (user != null) {

			HttpSession session = request.getSession();
			session.setAttribute("user", user);

			if (user.getRole().equals("admin")) {

				response.sendRedirect("ProductController");

			} else {

				response.sendRedirect("UserHome.jsp");

			}

		} else {

			response.sendRedirect("login.jsp");

		}
	}
}