package com.tap.servlet;
   import java.io.IOException;
	import java.io.PrintWriter;

import com.tap.daoimp.UserDAOImp;

import com.tap.model.userInfo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
	import jakarta.servlet.http.HttpServletRequest;
	import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/registrationServlet")
	public class RegistrationServlet extends HttpServlet{
		@Override
		protected void service(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
		{String name=request.getParameter("name");
		String email=request.getParameter("email");
		String password=request.getParameter("password");
		String address=request.getParameter("address");
		long phonenumber=Long.parseLong(request.getParameter("phonenumber"));
		PrintWriter out=response.getWriter();	
		
		
		UserDAOImp udi=new UserDAOImp();
		userInfo user=new userInfo(name,email,password,address,phonenumber);
		int res=udi.insertUser(user);
		if(res==1)
		{
	
			response.sendRedirect("login.html");

		}
		
		else
		{
			out.print(name+"You have  not Registered ");
		}
		
		
		
		
		}

	}

