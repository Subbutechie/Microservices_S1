package com.repo;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.entity.product;


@Repository("repository")
public interface Product_repo extends JpaRepository<product, Integer>{
	
	@Query("select p from product p where p.price > :price")
	List<product> getProductByPrice(@Param("price") double price);
	
	@Query("select p from product p")
	Page<product> getfewProducts(Pageable pageable);

}
