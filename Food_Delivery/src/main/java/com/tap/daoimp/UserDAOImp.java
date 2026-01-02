package com.tap.daoimp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.tap.dao.UserDao;

import com.tap.model.userInfo;


public class UserDAOImp implements UserDao {
private static final String URL = "jdbc:mysql://localhost:3306/registrationdetails";
private static final String USERNAME = "root";
private static final String PASSWORD = "Sandy@2004";
String addUser="insert into user(name,email,password,address,phonenumber) values(?,?,?,?,?)";
String getUser="select password from user where email=? ";

	@Override
	public int  insertUser(userInfo user) {
		int res=0;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(URL,USERNAME, PASSWORD);
			PreparedStatement preparestatement=con.prepareStatement(addUser);
			preparestatement.setString(1,user.getName());
			preparestatement.setString(2,user.getEmail());
			preparestatement.setString(3,user.getPassword());
			preparestatement.setString(4,user.getAddress());
			preparestatement.setLong(5,user.getPhonenumber());
			 res=preparestatement.executeUpdate();
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
		
		
	}

	@Override
	public String getUser(String email) {
		String password=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection(URL,USERNAME, PASSWORD);
			PreparedStatement preparestatement=con.prepareStatement(getUser);
	
			preparestatement.setString(1,email);
		ResultSet res=	preparestatement.executeQuery();
		while(res.next())
		{
			 password=res.getString("password");
		}
			

			 
			
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return password;
	}

	
}
