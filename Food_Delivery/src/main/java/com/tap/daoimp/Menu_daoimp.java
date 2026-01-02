package com.tap.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.Menu_dao;
import com.tap.model.Menu;
import com.tap.model.user;
import com.tap.utilty.Connectivity;

public class Menu_daoimp implements Menu_dao{
	String insert_menu="insert into `menudao`(`restaurantId`,`itemName`,`description`,`price`,`isAvailable`,`imagePath`)values(?,?,?,?,?,?)";
	String get_menu="select * from menudao where menuId=?";
	String update_menu="update menudao set itemName=?,description=?,price=? where menuId=? ";
	String delete_menu="delete from menudao where menuId=?";
	String get_all_menu="select * from menudao ";
	String getMenubyRestaurantId="select * from menudao where restaurantId=?";
	

	@Override
	public void insertOrder(Menu menu) {
		Connection connection=Connectivity.connection();
		PreparedStatement preparestatement;
		try {
			preparestatement = connection.prepareStatement(insert_menu);
			preparestatement.setInt(1,menu.getRestaurantId());
			preparestatement.setString(2,menu.getItemName());
			preparestatement.setString(3,menu.getDescription());
			preparestatement.setInt(4, menu.getPrice());
			preparestatement.setString(5,menu.getIsAvailable());
			preparestatement.setString(6,menu.getImagePath());
			preparestatement.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		

	
	}

	@Override
	public Menu getOrder(int menuId) {
		Connection connection=Connectivity.connection();
		Menu menu=null;
		try {
			PreparedStatement preparestatement=connection.prepareStatement(get_menu);
			preparestatement.setInt(1, menuId);
			ResultSet res=preparestatement.executeQuery();
			while(res.next())
			{
				int menuId1=res.getInt("menuId");
				int restaurantId=res.getInt("restaurantId");
				String itemName=res.getString("itemName");
				String description=res.getString("description");
				int price=res.getInt("price");
				String isAvailable=res.getString("isAvailable");
				String imagePath=res.getString("imagePath");
				menu=new Menu(menuId1,restaurantId,itemName,description,price,isAvailable,imagePath);
				
			}
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return menu;
		
	}

	@Override
	public void updateOrder(Menu menu) {
		
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(update_menu);
			preparestatement.setString(1,menu.getItemName());
			preparestatement.setString(2, menu.getDescription());
			preparestatement.setInt(3, menu.getPrice());
			preparestatement.setInt(4,menu.getMenuId());
			preparestatement.executeUpdate();
		}
		catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteOrder(int menuId) {
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(delete_menu);
			
			preparestatement.setInt(1,menuId);
			preparestatement.executeUpdate();	
		}
		
		

			catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		

		
	}

	@Override
	public List<Menu> getAllMenu() {
		List<Menu>menuList=new ArrayList<>();
		
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(get_all_menu);
			ResultSet rs=preparestatement.executeQuery();
			while(rs.next())
			{
				Menu menu=new Menu();
				menu.setMenuId(rs.getInt("menuId"));
				menu.setRestaurantId(rs.getInt("restaurantId"));
				menu.setItemName(rs.getString("itemName"));
				menu.setDescription(rs.getString("description"));
				menu.setPrice(rs.getInt("price"));
				menu.setIsAvailable(rs.getString("isAvailable"));
				menu.setImagePath(rs.getString("imagePath"));
				menuList.add(menu);
				
		
			}}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
			
		
		
		
		return menuList;
	}

	@Override
	public List<Menu> getMenubyRestaurantId(int restaurantId) {
List<Menu>menuList=new ArrayList<>();
		
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(getMenubyRestaurantId);
		      preparestatement.setInt(1, restaurantId);
			ResultSet rs=preparestatement.executeQuery();
			while(rs.next())
			{
				Menu menu=new Menu();
				menu.setMenuId(rs.getInt("menuId"));
				menu.setRestaurantId(rs.getInt("restaurantId"));
				menu.setItemName(rs.getString("itemName"));
				menu.setDescription(rs.getString("description"));
				menu.setPrice(rs.getInt("price"));
				menu.setIsAvailable(rs.getString("isAvailable"));
				menu.setImagePath(rs.getString("imagePath"));
				menuList.add(menu);
				
		
			}}
			catch(SQLException e)
			{
				e.printStackTrace();
			}
			
		
		
		
		return menuList;
	}
	

}
