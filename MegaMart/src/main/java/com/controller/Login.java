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

		UserDAOInterface dao = new UserDAO();

		UserModel user = dao.selectUser(lm);

		if (user != null) {

			HttpSession session = request.getSession();
			session.setAttribute("user", user);

			// Print role for debugging
			System.out.println("User role: " + user.getRole());

			if ("admin".equalsIgnoreCase(user.getRole())) {

				response.sendRedirect("ProductController");

			} else {

				response.sendRedirect("home.jsp");

			}

		} else {

			response.sendRedirect("login.jsp");
		}
	}
}