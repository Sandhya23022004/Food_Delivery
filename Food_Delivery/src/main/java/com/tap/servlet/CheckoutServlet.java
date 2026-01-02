package com.tap.servlet;

import java.io.IOException;
import java.sql.Timestamp;


import com.tap.daoimp.OrderItem_daoimp;
import com.tap.daoimp.Order_daoimp;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.model.OrderItem;

import com.tap.model.userInfo;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
HttpSession session=req.getSession();
Cart cart=(Cart)session.getAttribute("cart");
userInfo user=(userInfo)session.getAttribute("user");
int restaurantId=(Integer)session.getAttribute("oldRestaurantId");
String address=req.getParameter("address");
String paymentMode=req.getParameter("paymentMethod");
if(user==null)
{
	RequestDispatcher rd=req.getRequestDispatcher("login.html");
	rd.forward(req, resp);
	
}

if(cart!=null &&user!=null&&!cart.getItems().isEmpty())
{
	Order order=new Order();
	order.setUserId(user.getUserId());
	order.setRestaurantId(restaurantId);
	order.setOrderDate(new Timestamp(System.currentTimeMillis()));
	order.setAddress(address);
	order.setStatus("delivered");
	order.setPaymentMode(paymentMode);
	float totalAmount=0.0f;
	for (CartItem item :cart.getItems().values()){
		totalAmount=(float) (totalAmount+item.getQuantity()*item.getPrice());
	}
	order.setTotalAmount(totalAmount);
	Order_daoimp orderdaoimp=new Order_daoimp();
	int orderId=orderdaoimp.insertOrder(order);
	for (CartItem item : cart.getItems().values()) {
		int itemId=item.getItemId();
		int quantity=item.getQuantity();
		double totalPrice=item.getPrice();
		OrderItem orderitem=new OrderItem();
	orderitem.setOrderId(orderId);
	orderitem.setMenuId(itemId);
orderitem.setQuantity(quantity);
orderitem.setTotalAmount(totalPrice);
OrderItem_daoimp orderitemdao=new OrderItem_daoimp();

orderitemdao.insertOrderitem(orderitem);
		
	}
	session.removeAttribute("cart");
	session.removeAttribute("oldRestaurantId");
	resp.sendRedirect("orderconfirmation.jsp");
	
}
else
{
	resp.sendRedirect("cart.jsp");
}


}
}