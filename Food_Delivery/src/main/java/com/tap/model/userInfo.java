package com.tap.model;



public class userInfo {
	private int userId;
	private String name;
	private String email;
	private String password;
	private String address;
	private long phonenumber;
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public long getPhonenumber() {
		return phonenumber;
	}
	public void setPhonenumber(long phonenumber) {
		this.phonenumber = phonenumber;
	}
	@Override
	public String toString() {
		return "userInfo [userId=" + userId + ", name=" + name + ", email=" + email + ", password=" + password
				+ ", address=" + address + ", phonenumber=" + phonenumber + "]";
	}
	public userInfo(int userId, String name, String email, String password, String address, long phonenumber) {
		super();
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.password = password;
		this.address = address;
		this.phonenumber = phonenumber;
	}
	public userInfo( String name, String email, String password, String address, long phonenumber) {
		super();
		this.name = name;
		this.email = email;
		this.password = password;
		this.address = address;
		this.phonenumber = phonenumber;
	}
	public userInfo() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
