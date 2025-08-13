package com.clientObjects;

public class productsInCart {
	
	
	private int product_id ;
	private String product_name;
	private double price;
	private int quantity;
	
	public productsInCart(int product_id, String product_name, double price, int quantity) {
		super();
		this.product_id = product_id;
		this.product_name = product_name;
		this.price = price;
		this.quantity = quantity;
	}
	public productsInCart() {
		super();
	}
	@Override
	public String toString() {
		return "product [product_id=" + product_id + ", product_name=" + product_name + ", price=" + price
				+ ", quantity=" + quantity + "]";
	}
	
	
	
	
}
