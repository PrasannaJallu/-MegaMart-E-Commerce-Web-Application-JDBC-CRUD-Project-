package com.controller;

import java.io.IOException;
import java.util.List;

import com.DAO.ProductDAO;
import com.DAO.ProductDAOImpl;
import com.model.ProductModel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/ViewProducts")
public class ViewProducts extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		ProductDAO dao = new ProductDAOImpl();

		List<ProductModel> list = dao.getAllProducts();

		request.setAttribute("products", list);

		request.getRequestDispatcher("user_products.jsp")
				.forward(request, response);
	}
}