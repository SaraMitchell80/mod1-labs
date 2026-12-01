package Lab05;

import java.util.LinkedList;
import java.util.Queue;

public class Program {
	
	static Queue<ShoppingBasket> baskets = new LinkedList<>();
	
	public static void main(String[] args) {
		
		ShoppingBasket basket1 = new ShoppingBasket();
		basket1.add(new ShoppingBasketItem("Laptop", 1, 899.99));
		
		ShoppingBasket basket2 = new ShoppingBasket();
		basket2.add(new ShoppingBasketItem("Keyboard", 1, 49.99));
		
		ShoppingBasket basket3 = new ShoppingBasket();
		basket3.add(new ShoppingBasketItem("Mouse", 2, 19.50));

		baskets.add(basket1);
		baskets.add(basket2);
		baskets.add(basket3);
		processBaskets();
	}
		
		public static void processBaskets() {
		    while (!baskets.isEmpty()) {
		        ShoppingBasket current = baskets.poll();
		        System.out.println("Processing basket:");
		        for (ShoppingBasketItem item : current.items) {
		            System.out.println("  - " + item.getDetails());
		        }
		      }
		        
		    }
	}