package com.tap.dao;

import java.util.List;

import com.tap.model.Restaurant;


public interface restaurant_dao {
	   void  insertRestaurant(Restaurant restaurant);
	   Restaurant  getRestaurant(int restaurantId);
      void updateRestaurant(Restaurant restaurant);
      void deleteRestaurant(int RestaurantId);
     List<Restaurant> getAll();
      
	
	

}
