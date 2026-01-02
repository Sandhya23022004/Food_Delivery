package com.tap.dao;

import java.util.List;

import com.tap.model.user;

public interface user_dao {
	   void insertUser(user user);
      user  getUser(int userid);
      void updateUser(user user);
      void deleteUser(int userid);
      List<user> getAllUsers();
	  int insert(user user);
	  String getUser(String email);
      
	
	

}
