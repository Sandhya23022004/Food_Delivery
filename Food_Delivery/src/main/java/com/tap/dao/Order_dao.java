package com.tap.dao;

import java.util.List;

import com.tap.model.Order;




public interface Order_dao {
	   int  insertOrder(Order order);
      Order getOrder(int orderId);
      void updateOrder(Order order);
      void deleteOrder(int orderId);
      List<Order>getAll();
      
      
	
	

}
