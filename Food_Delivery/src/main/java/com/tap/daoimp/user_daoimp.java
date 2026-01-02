package com.tap.daoimp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.user_dao;
import com.tap.model.user;
import com.tap.utilty.Connectivity;

public class user_daoimp  implements user_dao
{
String insert_query="insert into userdao (`username`,`password`,`email`,`phone`,`address`,`role`,`createddate`,`lastlogindate`) values(?,?,?,?,?,?,?,?) ";
String select_query="select * from userdao where userid= ? ";
String delete_query="delete from userdao where userid=? ";
String insert="insert into userdao (`username`,`password`,`email`,`phone`,`address`) values(?,?,?,?,?) ";


	@Override
	public void insertUser(user user) {
		
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(insert_query);
			preparestatement.setString(1,user.getUsername());
			preparestatement.setString(2,user.getPassword());
			preparestatement.setString(3,user.getEmail());
			preparestatement.setLong(4,user.getPhone());
			preparestatement.setString(5,user.getAddress());
			preparestatement.setString(6,user.getRole());
			preparestatement.setTimestamp(7,new Timestamp(System.currentTimeMillis()));
			preparestatement.setTimestamp(8,new Timestamp(System.currentTimeMillis()));
			preparestatement.executeUpdate();
				
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
				
	}
	
	@Override
	public int insert(user user) {
		int res=0;
		
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(insert);
			preparestatement.setString(1,user.getUsername());
			preparestatement.setString(2,user.getPassword());
			preparestatement.setString(3,user.getEmail());
			preparestatement.setLong(4,user.getPhone());
			preparestatement.setString(5,user.getAddress());
			
			res=preparestatement.executeUpdate();
				
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return res;
				
	}

	@Override
	public user getUser(int id) {
		Connection connection=Connectivity.connection();
		user user=null;
		try {
			PreparedStatement preparestatement=connection.prepareStatement(select_query);
		preparestatement.setInt(1,id);
		ResultSet res=preparestatement.executeQuery();
		
		while(res.next())
		{
			int userid=res.getInt("userid");
			String username=res.getString("username");
			String password=res.getString("password");
			String email=res.getString("email");
			long phone=res.getLong("phone");
			String address=res.getString("address");
			String role=res.getString("role");
			Timestamp createddate=res.getTimestamp("createddate");
			Timestamp lastlogindate=res.getTimestamp("lastlogindate");
			user=new user(userid,username,password,email,phone,address,role,createddate,lastlogindate);

			
			
		}
		}
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return user;
		
		
		
		
		
		
	} 

	@Override
	public void deleteUser(int userid) {
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(delete_query);
			
			preparestatement.setInt(1,userid);
			preparestatement.executeUpdate();	
		}
		
		

			catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	}

	@Override
	public void updateUser(user user) {
		String update_user="update `userdao` set password=? ,email=?, address=?, role=? where `userid`= ?";
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(update_user);
			preparestatement.setString(1,user.getPassword());
			preparestatement.setString(2,user.getEmail());
		    preparestatement.setString(3,user.getAddress());
			preparestatement.setString(4,user.getRole());
			preparestatement.setInt(5,user.getUserid());
			preparestatement.executeUpdate();
		}

		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
}

	
	@Override
	public List<user> getAllUsers() {
		List<user>userList=new ArrayList<>();
		String getAll_query="Select * from userdao";
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(getAll_query);
			ResultSet rs=preparestatement.executeQuery();
			while(rs.next())
			{
		 user user=new user();
		 user.setUserid(rs.getInt("userid"));
		 user.setUsername(rs.getString("username"));
		 user.setPassword(rs.getString("password"));
		 user.setEmail(rs.getString("email"));
		 user.setPhone(rs.getInt("phone"));
		 user.setAddress(rs.getString("address"));
		 user.setRole(rs.getString("role"));
		 user.setCreateddate(rs.getTimestamp("createddate"));
		 user.setLastlogindate(rs.getTimestamp("lastlogindate"));
		 userList.add(user);
		 
			}}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
			
		
		
		
		return userList;
	}
//	@Override
//	public String getUser(String email) {
//		String password=null;
//		Connection connection=Connectivity.connection();
//		try {
//			
////			PreparedStatement preparestatement=connection.prepareStatement(getUser);
////	
////			preparestatement.setString(1,email);
////		ResultSet res=	preparestatement.executeQuery();
////		while(res.next())
////		{
////			 password=res.getString("password");
////		}
////			
//
//			 
//			
////		} catch (ClassNotFoundException e) {
////			e.printStackTrace();
////		} catch (SQLException e) {
////			// TODO Auto-generated catch block
////			e.printStackTrace();
////		}
////		
////		return password;
//	}

	@Override
	public String getUser(String email) {
		// TODO Auto-generated method stub
		return null;
	}

	
}



