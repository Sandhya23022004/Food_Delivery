package com.tap.model;

public class OrderItem {
	private int orderItemId;

	private int orderId;
	
	private int totalAmount;

	private int quantity;
	private int menuId;
	public int getOrderItemId() {
		return orderItemId;
	}
	public void setOrderItemId(int orderItemId) {
		this.orderItemId = orderItemId;
	}
	public int getOrderId() {
		return orderId;
	}
	public void setOrderId(int orderId) {
		this.orderId = orderId;
	}
	public int getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(int totalAmount) {
		this.totalAmount = totalAmount;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	public int getMenuId() {
		return menuId;
	}
	public void setMenuId(int menuId) {
		this.menuId = menuId;
	}
	@Override
	public String toString() {
		return "OrderItem [orderItemId=" + orderItemId + ", orderId=" + orderId + ", totalAmount=" + totalAmount
				+ ", quantity=" + quantity + ", menuId=" + menuId + "]";
	}
	public OrderItem(int orderItemId, int orderId, int totalAmount, int quantity, int menuId) {
		super();
		this.orderItemId = orderItemId;
		this.orderId = orderId;
		this.totalAmount = totalAmount;
		this.quantity = quantity;
		this.menuId = menuId;
	}
	public OrderItem() {
		super();
		// TODO Auto-generated constructor stub
	}
	public void setTotalAmount(double totalPrice) {
		// TODO Auto-generated method stub
		
	}
}