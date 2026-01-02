package com.tap.model;


import java.util.HashMap;
import java.util.Map;

public class Cart {
	  private Map<Integer,CartItem>items;
	  public Cart()
	  {
		  this.items=new HashMap<>();
		  }
	  public void addItem(CartItem item)
	  {
		  int itemId=item.getItemId();
		  if(items.containsKey(itemId)) {
			  CartItem existingItem=items.get(itemId);
			 int newquantity= item.getQuantity();
			 int oldQuantity=existingItem.getQuantity();
			 int sumQuantity=newquantity+oldQuantity;
			 existingItem.setQuantity(sumQuantity);
			 
			  
			  
		  }
		  else
		  {
			  items.put(itemId,item);
		  }
	  }
	  public void updateItem(int itemId,int quantity)
	  {
		  if(items.containsKey(itemId))
		  {
			  if(quantity<=0)
				  
			  {
				  items.remove(itemId);
			  }
			  else
			  {
				  CartItem existingcartItem=items.get(itemId);
				  existingcartItem.setQuantity(quantity);
			  }
		  }
	  }
	  public void removeItem(int itemId)
	  {
		  items.remove(itemId);
	  }
	  public Map<Integer,CartItem>getItems()
	  {
		  return items;
	  }
	  public double getTotalPrice()
	  {double totalprice=0.0;
	  
	  for(CartItem item:items.values())
	  { totalprice=totalprice+item.getPrice()*item.getQuantity();
	 }
	 return totalprice;
		  
	  }
	  public void clear()
	  {
		  items.clear();
	  }
	  
	  
	  
	
	 
	

}
