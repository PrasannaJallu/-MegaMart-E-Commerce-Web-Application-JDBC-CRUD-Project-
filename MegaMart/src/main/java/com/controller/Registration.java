package com.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.DAO.UserDAO;
import com.model.UserModel;

@WebServlet("/Registration")
public class Registration extends HttpServlet {

	

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String name=request.getParameter("name");
		String email=request.getParameter("email");
		String mobile=request.getParameter("mobile");
		String password=request.getParameter("password");
		String address=request.getParameter("address");
		 System.out.println("controller data: " 
	                +"name:"+ name + "-"+"email:" + email + "-"+"mobile:" + mobile + "-"+"password:" + password+"-"+"address:"+address);
		 
		 UserModel u=new UserModel();
		 u.setName(name);
		 u.setEmail(email);
		 u.setMobile(mobile);
		 u.setPassword(password);
		 u.setAddress(address);
		 
		 UserDAO ud=new UserDAO();
		 String status=ud.insertUser(u);
		 
		 if (status.equals("success")) {
             System.out.println("Login success");
             RequestDispatcher rd = request.getRequestDispatcher("login.jsp");
             rd.forward(request, response);
         } else {
             System.out.println("Login failed");
             RequestDispatcher rd = request.getRequestDispatcher("index.jsp");
             rd.forward(request, response);
         }
		 
	}

}
