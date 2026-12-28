package com.productapp.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.productapp.model.Product;
 

@Repository
public interface IProductRepository extends JpaRepository<Product, Integer> {

	// Derived query - properties
	// Method need to follow certain pattern like readBy, getBy, findBy --> eg:- readByBrand
	
	List<Product> findByBrand(String brand);
	List<Product> readByBrandAndProductNameContaining(String brand, String prodcutName);
	
	// Custom query - JPQL- 
	// Entity class name and it's properties 
	// Method name can be any but should be annotated with @Query annotation 
	
	@Query("from Product p where p.category=?1")
	List<Product> getByCat(String category);
	
	@Query("""
			from Product p where p.brand=?1
			and p.price<?2					
		   """)
	List<Product > getByBrandPriceLess(String brand,double price);

	
	
	//native query
	//SQL queries are used.
	//Method name can be any. Should be annotated with @Query with attributes
	
	@Query(value = "select * from product where cost<?1", nativeQuery = true)
	List<Product> getByLesserPrice(double price);
	
	@Query(value = """
			select * from product where category=?1 and product_name like ?2
			""", nativeQuery = true)
	List<Product> getByCategoryName(String category, String productName);
	
	
	//Named query
	//Method name can be any. Should be annotated with @Query with attributes
	
	@Query(name = "getProductsByBrand")
	List<Product> getProductByBrand(String brand);
	@Query(name = "getByCatPriceLess")
	List<Product> getByCatPriceLess(String category, double price);
	 	
		
}
 