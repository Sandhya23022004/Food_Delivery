package com.tap.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import com.tap.daoimp.UserDAOImp;
import com.tap.daoimp.user_daoimp;
import com.tap.model.userInfo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/loginServlet")
public class LoginServlet  extends HttpServlet{
	@Override
	protected void service(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
	{
	String email=request.getParameter("email");
	String password=request.getParameter("password");
	
	UserDAOImp udi=new UserDAOImp();
	String originalpassword=udi.getUser(email);
	
	
	PrintWriter out=response.getWriter();
	userInfo user=new userInfo();
	
	if(originalpassword==null)
	{
		out.print("please register");
	}
	else if(password.equals(originalpassword))
	{
		 HttpSession session = request.getSession(true);
         session.setAttribute("user", user);
		
		response.sendRedirect("restaurant");
	}

	else
	{
		out.print("incorrect password");
	}
	
	}

}
