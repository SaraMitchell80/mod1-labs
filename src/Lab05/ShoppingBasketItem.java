package Lab05;

public class ShoppingBasketItem {
	
	public String productName;
	public int quantity;
	public double price;
	
	public ShoppingBasketItem(String productName, int quantity,double price) {
		this.productName = productName;
		this.quantity = quantity;
		this.price = price;
	}
		
	public String getDetails() {
		return String.format("%s x%d (£%.2f)", productName, quantity, price);
	}
}
