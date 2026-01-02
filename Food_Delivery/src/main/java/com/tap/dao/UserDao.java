package com.tap.dao;

import com.tap.model.userInfo;

public interface UserDao {
	  int insertUser(userInfo user);
	  String getUser(String email);
	  
     
}
