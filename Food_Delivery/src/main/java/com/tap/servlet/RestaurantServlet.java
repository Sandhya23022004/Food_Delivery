package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.daoimp.Restaurant_daoimp;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/restaurant")
public class RestaurantServlet extends HttpServlet{
@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		Restaurant_daoimp rdi=new Restaurant_daoimp();
		List<Restaurant>allrestaurant=rdi.getAll();
		req.setAttribute("allrestaurant", allrestaurant);
		RequestDispatcher rd=req.getRequestDispatcher("restaurant.jsp");
		rd.forward(req, resp);
		
	}

}
