package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.clientObjects.productsInCart;
import com.entity.cart;
import com.entity.product;
import com.service.cartService;

@RestController
@RequestMapping("/cart")
public class cartController {
	
	@Autowired
	private cartService cartservice;
	
	@PostMapping("/add")
	public ResponseEntity<?> addTocart(@RequestBody cart cartobj) {
		return cartservice.addProductToCart(cartobj);
	}
	
	@GetMapping("/{id}")
	public product getProductFromCart(@PathVariable int id) {
		System.out.println("Product -----"+ cartservice.fetchProductByCartId(id));
		return cartservice.fetchProductByCartId(id);
	}

}
