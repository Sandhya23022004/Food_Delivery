package com.tap.dao;

import java.util.List;

import com.tap.model.Menu;

public interface Menu_dao {

	   void  insertOrder(Menu menu);
	      Menu  getOrder(int menuId);
	      void updateOrder(Menu menu);
	      void deleteOrder(int menuId);
	      List<Menu> getAllMenu();
	     List<Menu> getMenubyRestaurantId(int restaurantId);
	      
}
