package com.tap.daoimp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.Orderitem_dao;


import com.tap.model.OrderItem;
import com.tap.utilty.Connectivity;


public class OrderItem_daoimp  implements Orderitem_dao
{
	String insert_orderitem="insert into orderitemdao(orderId,totalAmount,quantity,menuId) values(?,?,?,?)";
	String get_orderitem="select * from orderitemdao where orderItemId=?";
	String update_orderitem="update orderitemdao set totalAmount=? where orderItemId=?";
	String delete_orderitem="delete from orderitemdao where orderItemId=?";
	String getAll_orderitem="select * from orderitemdao";
	
	
	@Override
	public void  insertOrderitem(OrderItem orderitem) {
		Connection connection =Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(insert_orderitem);
			
			preparestatement.setInt(1,orderitem.getOrderId());
		
			preparestatement.setInt(2, orderitem.getTotalAmount());
			
			preparestatement.setInt(3, orderitem.getQuantity());
			preparestatement.setInt(4, orderitem.getMenuId());
			preparestatement.executeUpdate();
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	
		
	}

	@Override
	public OrderItem getOrderitem(int orderItemId) {
		Connection connection =Connectivity.connection();
		OrderItem orderitem=null;
		try {
			PreparedStatement preparestatement=connection.prepareStatement(get_orderitem);
			preparestatement.setInt(1,orderItemId);
			ResultSet res=preparestatement.executeQuery();
			while(res.next())
			{
				int orderItemId1=res.getInt("orderItemId");
				int orderId=res.getInt("orderId");
				
				int totalAmount=res.getInt("totalAmount");
				int quantity=res.getInt("quantity");
				int menuId=res.getInt("menuId");
				 orderitem=new OrderItem(orderItemId1,orderId,totalAmount,quantity,menuId);
				
		}
			
			
}
		catch (SQLException e) {
			// TODO Auto-generated catch block
			
			e.printStackTrace();
		}
		return orderitem;
	}

	@Override
	public void  updateOrderitem(OrderItem orderitem) {
		
		Connection connection =Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(update_orderitem);
			
			preparestatement.setInt(1,orderitem.getTotalAmount());
			preparestatement.setInt(2, orderitem.getOrderItemId());
			preparestatement.executeUpdate();
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		
	}

	@Override
	public void deleteOrderitem(int orderItemId) {
		
		Connection connection =Connectivity.connection();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(delete_orderitem);
			
			preparestatement.setInt(1,orderItemId);
			
			preparestatement.executeUpdate();
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	
		
	}

	@Override
	public List<OrderItem> getAll() {
		Connection connection =Connectivity.connection();
		List<OrderItem>orderitem=new ArrayList();
		try {
			PreparedStatement preparestatement=connection.prepareStatement(getAll_orderitem);
		ResultSet res=preparestatement.executeQuery();
		while(res.next())
		{
			OrderItem order=new OrderItem();
			order.setOrderItemId(res.getInt("orderItemId"));
			order.setOrderId(res.getInt("orderId"));
			
			order.setTotalAmount(res.getInt("totalAmount"));
			order.setQuantity(res.getInt("quantity"));
			order.setQuantity(res.getInt("menuId"));

			orderitem.add(order);
			
			}
		
		
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return orderitem;
	}

}
