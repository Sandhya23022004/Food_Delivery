package com.tap.dao;

import java.util.List;

import com.tap.model.OrderItem;



public interface Orderitem_dao {
	  void  insertOrderitem(OrderItem orderitem);
      OrderItem getOrderitem(int orderItemId);
      void updateOrderitem(OrderItem orderitem);
      void deleteOrderitem(int orderItemId);
      List<OrderItem>getAll();
      
	
	

}
