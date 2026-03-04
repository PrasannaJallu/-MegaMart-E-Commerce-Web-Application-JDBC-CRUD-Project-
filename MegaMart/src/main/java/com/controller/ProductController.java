package com.controller;

import java.io.IOException;
import java.util.List;

import com.DAO.ProductDAO;
import com.DAO.ProductDAOImpl;
import com.model.ProductModel;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/ProductController")
public class ProductController extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		ProductDAO dao = new ProductDAOImpl();

		if (action != null && action.equals("delete")) {

			int id = Integer.parseInt(request.getParameter("id"));
			dao.deleteProduct(id);

			response.sendRedirect("ProductController");

		} else if (action != null && action.equals("edit")) {

			int id = Integer.parseInt(request.getParameter("id"));

			ProductModel p = dao.getProductById(id);

			request.setAttribute("productId", p.getProductId());
			request.setAttribute("name", p.getName());
			request.setAttribute("price", p.getPrice());
			request.setAttribute("quantity", p.getQuantity());

			List<ProductModel> list = dao.getAllProducts();
			request.setAttribute("products", list);

			request.getRequestDispatcher("product.jsp").forward(request, response);

		} else {

			List<ProductModel> list = dao.getAllProducts();
			request.setAttribute("products", list);

			request.getRequestDispatcher("product.jsp").forward(request, response);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String action = request.getParameter("action");

		ProductDAO dao = new ProductDAOImpl();

		String name = request.getParameter("name");
		double price = Double.parseDouble(request.getParameter("price"));
		int quantity = Integer.parseInt(request.getParameter("quantity"));

		ProductModel p = new ProductModel();

		p.setName(name);
		p.setPrice(price);
		p.setQuantity(quantity);

		if (action.equals("Add")) {

			dao.insertProduct(p);

		} else if (action.equals("Update")) {

			int id = Integer.parseInt(request.getParameter("productId"));
			p.setProductId(id);

			dao.updateProduct(p);
		}

		response.sendRedirect("ProductController");
	}
}