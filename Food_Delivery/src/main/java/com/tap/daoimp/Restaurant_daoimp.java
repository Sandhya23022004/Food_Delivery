package com.tap.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;


import com.tap.dao.restaurant_dao;

import com.tap.model.Restaurant;
import com.tap.model.user;
import com.tap.utilty.Connectivity;


public class Restaurant_daoimp  implements restaurant_dao
{

	
		String insert_query="insert into restaurantdao(name,cusineType,deliveryTime,address,adminUserId,rating,isActive,imagePath) values (? , ? ,? ,? , ? , ? , ? , ?)";
		String select_query="select * from restaurantdao where restaurantId= ? ";
		String delete_query="delete from userdao where userid=? ";
		@Override
		public void insertRestaurant(Restaurant restaurant) {
				
				Connection connection=Connectivity.connection();
				try {
					PreparedStatement preparestatement=connection.prepareStatement(insert_query);
					preparestatement.setString(1,restaurant.getName());
					preparestatement.setString(2,restaurant.getCusineType());
					preparestatement.setString(3,restaurant.getDeliveryTime());
					preparestatement.setString(4,restaurant.getAddress());
					preparestatement.setInt(5,restaurant.getAdminUserId());
					preparestatement.setString(6,restaurant.getRating());;
					preparestatement.setString(7,restaurant.getIsActive());
					preparestatement.setString(8,restaurant.getImagePath());
					preparestatement.executeUpdate();
						
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		
	}

	@Override
	public Restaurant getRestaurant(int restaurantId) {
		Connection connection=Connectivity.connection();
		Restaurant restaurant=null;
		try {
			PreparedStatement preparestatement=connection.prepareStatement(select_query);
		preparestatement.setInt(1,restaurantId);
		ResultSet res=preparestatement.executeQuery();
		while(res.next())
		{
			int restaurantid=res.getInt("restaurantid");
			String name=res.getString("name");
			String cusineType=res.getString("cusineType");
			String deliveryTime=res.getString("deliveryTime");
		
		
			String address=res.getString("address");
			int adminUserId=res.getInt("adminUserId");
			String rating=res.getString("rating");
			String isActive=res.getString("isActive");
			String imagePath=res.getString("imagePath");
			restaurant=new Restaurant(restaurantid,name,cusineType,deliveryTime,address,adminUserId,rating,isActive,imagePath);
			
		}
		}
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return restaurant;

		
	
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		String update_restaurant="update `restaurantdao` set cusineType=? ,isActive=?, address=? where `restaurantid`= ?";
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(update_restaurant);
			preparestatement.setString(1,restaurant.getCusineType());
			preparestatement.setString(2,restaurant.getIsActive());
		    preparestatement.setString(3,restaurant.getAddress());
			preparestatement.setInt(4,restaurant.getRestaurantId());

			preparestatement.executeUpdate();
		}

		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	
	}

	@Override
	public void deleteRestaurant(int RestaurantId) {
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(delete_query);
			
			preparestatement.setInt(1,RestaurantId);
			preparestatement.executeUpdate();	
		}
		
		

			catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		
	}

	@Override
	public List<Restaurant> getAll() {
		List<Restaurant>restaurantList=new ArrayList<>();
		String getAll_query="Select * from restaurantdao";
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(getAll_query);
			ResultSet rs=preparestatement.executeQuery();
			while(rs.next())
			{
	Restaurant restaurant=new Restaurant();
		 restaurant.setRestaurantId(rs.getInt("restaurantid"));
		 restaurant.setName(rs.getString("name"));
		 restaurant.setCusineType(rs.getString("cusineType"));
		 restaurant.setDeliveryTime(rs.getString("deliveryTime"));
	
		 restaurant.setAddress(rs.getString("address"));
		 restaurant.setAdminUserId(rs.getInt("adminUserId"));
		 restaurant.setRating(rs.getString("rating"));
		 
		 restaurant.setIsActive(rs.getString("isActive"));
		 restaurant.setImagePath(rs.getString("imagePath"));
		 restaurantList.add(restaurant);
		 
			}}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
		return restaurantList;
	}

	
}
