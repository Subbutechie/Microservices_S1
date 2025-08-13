package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class cart {
	
	@Id
	private int cartId;
	
	private int productId;
	
	 private int quantity;

	public int getCartId() {
		return cartId;
	}

	public void setCartId(int cartId) {
		this.cartId = cartId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	@Override
	public String toString() {
		return "cart [cartId=" + cartId + ", productId=" + productId + ", quantity=" + quantity + "]";
	}
	
	 
	

}
