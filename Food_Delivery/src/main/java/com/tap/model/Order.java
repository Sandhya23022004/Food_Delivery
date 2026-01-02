package com.tap.model;

import java.sql.Timestamp;

/*import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;*/

public class Order {
	
		/*private static final String url="jdbc:mysql://localhost:3306/order";
		private static final String username="root";
		private static final String password="Sandy@2004";
		private static final String insert_query="insert into `order`(`orderid`,`price`,`orderitems`,`userid`) values(?,?,?,?)";
		public static void main(String[]args)
			{ 
				Connection con=null;
				PreparedStatement pstmt=null;
				try {//load the driver class
				Class.forName("com.mysql.cj.jdbc.Driver");
					System.out.println("driver loaded successfully");
					//establish the connection
				con=DriverManager.getConnection(url,username,password);
				System.out.println(con);
				Scanner sc=new Scanner(System.in);
	           	pstmt=con.prepareStatement(insert_query);
	           	String choice=null;
	           	do {
	           	System.out.println("enter the orderid");
	           	int orderid=sc.nextInt();
	           	System.out.println("enter the price");
	           	int price=sc.nextInt();
	           	System.out.println("enter the orderitems");
	           	String orderitems=sc.next();
	           	System.out.println("enter the userid");
	           	int userid=sc.nextInt();
	           	pstmt.setInt(1,orderid);
	           	pstmt.setInt(2,price);
	           	pstmt.setString(3,orderitems);
	           	pstmt.setInt(4,userid);
	           	pstmt.addBatch();
	           	System.out.println("enter your choice(yes/no)");
	           	 choice=sc.next();
	           	}while(choice.equalsIgnoreCase("Yes"));
	           	int res[]=pstmt.executeBatch();
	           	for(int i=0;i<res.length;i++)
	           	{
	           		System.out.print(res[i]);
	           	}}
	           	catch (ClassNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				} catch (SQLException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				
				
	           	
	           	
				}*/
			
		
	           	
	           	
	           	
	           	
			
				
				
	
	
private int orderId;
private int userId;
private int restaurantId;
private Timestamp orderDate;
private float totalAmount;
private String status;
private String paymentMode;
private String address;
public int getOrderId() {
	return orderId;
}
public void setOrderId(int orderId) {
	this.orderId = orderId;
}
public int getUserId() {
	return userId;
}
public void setUserId(int userId) {
	this.userId = userId;
}
public int getRestaurantId() {
	return restaurantId;
}
public void setRestaurantId(int restaurantId) {
	this.restaurantId = restaurantId;
}
public Timestamp getOrderDate() {
	return orderDate;
}
public void setOrderDate(Timestamp orderDate) {
	this.orderDate = orderDate;
}
public float getTotalAmount() {
	return totalAmount;
}
public void setTotalAmount(float f) {
	this.totalAmount = f;
}
public String getStatus() {
	return status;
}
public void setStatus(String status) {
	this.status = status;
}
public String getPaymentMode() {
	return paymentMode;
}
public void setPaymentMode(String paymentMode) {
	this.paymentMode = paymentMode;
}
public String address() {
	return address;
}
public void setAddress(String address) {
	this.address = address;
}
@Override
public String toString() {
	return "Order [orderId=" + orderId + ", userId=" + userId + ", restaurantId=" + restaurantId + ", orderDate="
			+ orderDate + ", totalAmount=" + totalAmount + ", status=" + status + ", paymentMode=" + paymentMode + ", address=" + address+"]";
}
public Order(int orderId, int userId, int restaurantId, Timestamp orderDate, float totalAmount, String status,
		String paymentMode,String address) {
	super();
	this.orderId = orderId;
	this.userId = userId;
	this.restaurantId = restaurantId;
	this.orderDate = orderDate;
	this.totalAmount = totalAmount;
	this.status = status;
	this.paymentMode = paymentMode;
	this.address=address;
}
public Order( int userId, int restaurantId, float totalAmount, String status,
		String paymentMode,String address) {
	super();
	this.userId = userId;
	this.restaurantId = restaurantId;
	
	this.totalAmount = totalAmount;
	this.status = status;
	
	this.paymentMode = paymentMode;
	this.address=address;
}

public Order() {
	super();
	// TODO Auto-generated constructor stub
}
public String getAddress() {
	// TODO Auto-generated method stub
	return null;
}







}
