<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@page import="com.tap.model.Menu,java.util.List" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Restaurant Menu</title>
    <link rel="stylesheet" href="menu.css">
</head>
<body>
 

    <!-- NAVBAR -->
    <nav class="navbar">
        <div class="logo">🍽️ FoodieHub</div>
        <a href="restaurant.html" class="back-btn">⬅ Back</a>
    </nav>
   

    <!-- TITLE -->
    <h1 class="title">Our Menu</h1>

    <!-- MENU ITEMS -->
    <div class="menu-container">
    <%  List<Menu>allmenu=(List<Menu>)request.getAttribute("allmenu");
    for(Menu menu:allmenu)
    { %>
 

        <div class="menu-card">
            <img src=" <%=menu.getImagePath() %>" alt="<%=menu.getItemName()%>">
            <div class="menu-details">
                <h2><%=menu.getItemName() %></h2>
                <p class="description">
                    <%=menu.getDescription() %>
                </p>
                <div class="menu-footer">
                    <span class="price">₹<%=menu.getPrice() %></span>
                  <form action="cart">
                  <input type="hidden" name="menuId" value="<%=menu.getMenuId()%>">
                   <input type="hidden" name="restaurantId" value="<%=menu.getRestaurantId()%>">
                   <input type="hidden" name="quantity" value="1">
                  <input type="hidden" name="action" value="add">
                  <button class="cart-btn">Add to Cart</button>
                  </form>
                    
                </div>
            </div>
        </div>

     <%}
    	%>

    </div>

</body>
</html>