package com.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.clientObjects.productsInCart;
import com.entity.product;


@FeignClient(name = "product-service")	
public interface productClient {
	
	@GetMapping("/product/getProduct/{id}")
	public product getProductById(@PathVariable int id);
	
	
}
