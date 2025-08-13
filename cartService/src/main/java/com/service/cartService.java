package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.clientObjects.productsInCart;
import com.clients.productClient;
import com.entity.cart;
import com.entity.product;
import com.repository.cartRepository;

@Service
public class cartService {

	@Autowired
	private cartRepository repo;

	@Autowired
	private productClient productClient;

	// Method to add a product to the cart using productId
	public ResponseEntity<?> addProductToCart(cart cartobj) {
		// Fetch Product from Product Service using Feign Client
		// Call the Product Service
		
		product pro = productClient.getProductById(cartobj.getProductId());
		System.out.println(pro);
		cart co = new cart();
		co.setCartId(cartobj.getCartId());
		co.setProductId(cartobj.getProductId());
		co.setQuantity(cartobj.getQuantity());
		// Save to the Cart Repository
		cart cadded = repo.save(co);
		return ResponseEntity.ok(cadded);
	}

	public int getProductId(int id) {
		cart c = repo.findById(id).get();
		System.out.println(c);
		return c.getProductId();
	}

	public product fetchProductByCartId(int id) {
		int idPrd = getProductId(id);
		System.out.println("service-----"+productClient.getProductById(idPrd));
		return productClient.getProductById(idPrd);

	}

}
