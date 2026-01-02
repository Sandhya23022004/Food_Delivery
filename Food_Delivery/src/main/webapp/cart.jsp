<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@page import="com.tap.model.Cart,com.tap.model.CartItem" %>
    
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Your Cart | FoodieHub</title>
    <link rel="stylesheet" href="cart.css">
</head>
<body>

<!-- NAVBAR -->
<nav class="navbar">
    <div class="logo">🍽️ FoodieHub</div>
    <ul class="nav-links">
        <li><a href="#">Restaurants</a></li>
        <li><a href="#">Menu</a></li>
        <li><a href="#">🛒 Cart</a></li>
    </ul>
</nav>

<h1 class="title">Your Cart</h1>

<div class="cart-container">
<%Cart cart=(Cart)session.getAttribute("cart");
Integer restaurantId=(Integer)session.getAttribute("oldRestaurantId");
if(cart!=null &&!cart.getItems().isEmpty()){
	for(CartItem item:cart.getItems().values())
	{
		%>
		<!-- CART ITEM -->
    <div class="cart-item">
        <div class="item-info">
            <h3><%=item.getName() %></h3>
            <p class="price"><%=item.getPrice() %></p>
            <button class="note-btn">+ Add cooking instructions</button>
        </div>

        <div class="quantity-control">
        <form action="cart" style="display-inline">
        <input type="hidden" name="itemId" value="<%=item.getItemId()%>">
        <input  type="hidden" name="action" value="update">
        <input type="hidden" name="restaurantId" value="<%=restaurantId %>">
        <input type="hidden" name="quantity" value="<%=item.getQuantity()+1 %>">
        
        <button>+</button>
        
  </form>
            <span><%=item.getQuantity()%></span>
             <form action="cart" style="display-inline">
        <input type="hidden" name="itemId" value="<%=item.getItemId()%>">
        <input  type="hidden" name="action" value="update">
        <input type="hidden" name="restaurantId" value="<%=restaurantId %>">
        <input type="hidden" name="quantity" value="<%=item.getQuantity()-1 %>">
        
        
            
   <button <%if (item.getQuantity()==1){ %> disabled<%} %>> -</button>
   </form>
             
             
             
        </div>

        <div class="item-actions">
        <form action="cart">
        <input type="hidden" name="itemId" value="<%=item.getItemId() %>">
        <input type="hidden" name="restaurantId" value="<%=restaurantId %>">
        <input type="hidden" name="action" value="delete">
            
            <button class="remove-btn">Remove</button>
       
        </form> </div>
       
    </div>
		
	<% 	}%>
 

<!-- BILL DETAILS -->
    <div class="bill-details">
        <h3>Bill Details</h3>

        <div class="bill-row">
            <span>Item Total</span>
            <span>₹300</span>
        </div>

        <div class="bill-row">
            <span>Delivery Fee</span>
            <span>₹30</span>
        </div>

        <div class="bill-row">
            <span>GST & Restaurant Charges</span>
            <span>₹20</span>
        </div>

        <hr>

        <div class="bill-row total">
            <span>To Pay</span>
            <span><%=cart.getTotalPrice() %></span>
        </div>
    </div>

   
 

    <!-- ADD MORE -->
    <a href="menu?restaurantId=<%=session.getAttribute("oldRestaurantId") %>"> <button class="add-more">+ Add more items</button></a>
<%}
else{%>
	
	
   
      

<p style="text-align:center;color:#757575;">Your cart is empty</p>
<a href="restaurant"><button class="add-more">add items</button></a>
<%} %>

<%if(session.getAttribute("cart")!=null){
	

%>
<!-- CHECKOUT BAR -->

	
	<form action="checkout.jsp">

	    <button class="add-more">Proceed to Checkout</button>
	    </form>
	
	
<%} %>
   

    
</div>


</body>
</html>