package com.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.entity.product;
import com.repo.Product_repo;


@Service
public class Product_service {

	@Autowired
	@Qualifier("repository")
	Product_repo repo;

	public List<product> getAll() {		
		return repo.findAll();

	}

	public product getProductById(int id) {
		Optional<product> op =  repo.findById(id);
		
		return op.orElse(null);
		

	}

	public product addProduct(product prod) {
		return repo.save(prod);

	}

	public product updateProduct(int id, product prod) {
		
		product existing = getProductById(id);
		existing.setProduct_name(prod.getProduct_name());
		existing.setPrice(prod.getPrice());
		existing.setQuantity(prod.getQuantity());
		
		return repo.save(existing);

	}
	public void deleteProductById(int id) {
		 repo.deleteById(id);;

	}
	
	public List<product> getProductByPrice(double price){
		return repo.getProductByPrice(price);
	}
	
	public Page<product> getfewProducts(int page, int size){
		Pageable pageable = PageRequest.of(page, size);
		return repo.getfewProducts(pageable);
	}
	
}
