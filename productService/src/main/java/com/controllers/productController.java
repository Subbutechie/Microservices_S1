package com.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.entity.product;
import com.service.Product_service;

@RestController
@RequestMapping("/product")
public class productController {
	
	@Autowired
	 Product_service service;
	
	@GetMapping("/getAllProducts")
	public List<product> getAll() {

		return service.getAll();

	}

	
	@GetMapping("/getProduct/{id}")
	public ResponseEntity<product> getProductById(@PathVariable int id) {
		product op =  service.getProductById(id);
		System.out.println(op);
		return new ResponseEntity<>(op, HttpStatus.OK);
		

	}
	
	@PostMapping("/add")
	public ResponseEntity<product>addProduct(@RequestBody product prod) {
		service.addProduct(prod);
		return ResponseEntity.created(null).build() ;

	}
	
	
	@PutMapping("/update/{id}")
	public product updateProduct(@PathVariable int id, @RequestBody product prod) {
		
		return service.updateProduct(id, prod);

	}
	@DeleteMapping("/delete/{id}")
	public ResponseEntity<Void> deleteProductById(@PathVariable int id) {
		service.deleteProductById(id);		
		return ResponseEntity.noContent().build();

	}
	
	@GetMapping("/price>/{price}")
	public List<product> getProductByPrice(@PathVariable double price){
		return service.getProductByPrice(price);
	}
	
	@GetMapping("/numOfProducts")
	public Page<product> getfewProducts(@RequestParam(value = "page", defaultValue = "0") int page,
			@RequestParam(value = "size", defaultValue = "5")int size){
		return service.getfewProducts(page, size);
	}
	
	

}
