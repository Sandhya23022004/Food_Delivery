package com.tap.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.Order_dao;
import com.tap.model.Menu;
import com.tap.model.Order;
import com.tap.utilty.Connectivity;

public class Order_daoimp implements Order_dao
{
String insert_order="insert into orderdao(userId,restaurantId,orderDate,totalAmount,status,paymentMode,address)values(?,?,?,?,?,?,?)";
String get_order="select * from orderdao where orderId=?";
String update_order="update orderdao set totalAmount=?,status=? where userId=?";
String delete_order="delete from orderdao where orderId=?";
String get_all_order="select * from orderdao";
	@Override
	public int   insertOrder(Order order) {
		int orderId=0;
		
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(insert_order,Statement.RETURN_GENERATED_KEYS);
			preparestatement.setInt(1, order.getUserId());
			preparestatement.setInt(2, order.getRestaurantId());
			preparestatement.setTimestamp(3,new Timestamp(System.currentTimeMillis()));
			preparestatement.setFloat(4, order.getTotalAmount());
			preparestatement.setString(5, order.getStatus());
			preparestatement.setString(6,order.getPaymentMode());
			preparestatement.setString(7,order.getAddress());
			int affectedrows=	preparestatement.executeUpdate();
		
			if(affectedrows==0)
			{
				throw new SQLException("creating order failed no rows affected");
			}
			try(ResultSet generatedkeys=preparestatement.getGeneratedKeys()) {
				if(generatedkeys.next())
				{
					orderId=generatedkeys.getInt(1);
					
				}
				else
				{
					throw new SQLException("creating order failed no id obtained");

				}
				
				
			}
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return orderId;
		
		
	
		
	}

	@Override
	public Order getOrder(int orderId) {
		Connection connection=Connectivity.connection();
		Order order=null;
		try {
			PreparedStatement preparestatement=connection.prepareStatement(get_order);
			preparestatement.setInt(1, orderId);
			ResultSet res=preparestatement.executeQuery();
			while(res.next())
			{
			int orderId1=res.getInt("orderId");
				int userId=res.getInt("userId");

				int restaurantId=res.getInt("restaurantId");
				
				Timestamp orderDate=res.getTimestamp("orderDate");
				float totalAmount=res.getFloat("totalAmount");
				String status=res.getString("status");
				String paymentMode=res.getString("paymentMode");
				String address=res.getString("address");

				
				 order=new Order(orderId1,userId,restaurantId,orderDate,totalAmount,status,paymentMode,address);
				
				
				
			}
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return order;
		
		
	}

	@Override
	public void  updateOrder(Order order) {
		Connection connection=Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(update_order);
			preparestatement.setFloat(1,order.getTotalAmount());
			preparestatement.setString(2,order.getStatus());
			preparestatement.setInt(3, order.getOrderId());
			preparestatement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	
	}

	

	@Override
	public void deleteOrder(int orderId) {
		Connection connection=Connectivity.connection();

		try {
			PreparedStatement preparestatement=connection.prepareStatement(delete_order);
			preparestatement.setInt(1,orderId);
			preparestatement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public List<Order> getAll() {
		List<Order>orderList=new ArrayList();
		Connection connection=Connectivity.connection();

		try {
			PreparedStatement preparestatement=connection.prepareStatement(get_all_order);
			ResultSet res=preparestatement.executeQuery();
			while(res.next())
			{Order order=new Order();
				order.setOrderId(res.getInt("orderId"));
				order.setUserId(res.getInt("userId"));
				order.setRestaurantId(res.getInt("restaurantId"));
				order.setOrderDate(res.getTimestamp("orderDate"));
				order.setTotalAmount(res.getFloat("totalAmount"));
				order.setStatus(res.getString("status"));
				order.setPaymentMode(res.getString("paymentMode"));
				order.setPaymentMode(res.getString("address"));

				orderList.add(order);
			}
			
		
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return orderList;
	}

}
	