package com.productapp.service;

import java.util.List;

import com.productapp.exception.ProductNotFoundException;
import com.productapp.model.ProductDTO;

public interface IProductService {
	
	// inbuilt methods
	void addProduct(ProductDTO product);
	void updateProduct(ProductDTO product);
	void deleteProduct(int productId);	
	List<ProductDTO> getAllProduct();
	ProductDTO getById(int productId);
	
	
	// querying the database
	// derives queries
	List<ProductDTO> getByBrand(String brand) throws ProductNotFoundException;	
	List<ProductDTO> getByBrandNameContains(String brand,String name) throws ProductNotFoundException;
	
	// custom query
	List<ProductDTO> getByCat(String category) throws ProductNotFoundException;
	List<ProductDTO> getByBrandPriceLess(String brand,double price) throws ProductNotFoundException;
	
	//native query
	List<ProductDTO> getByLesserPrice(double price) throws ProductNotFoundException;
	List<ProductDTO> getByCategoryName(String category, String productName) throws ProductNotFoundException;
	
	//named query
	List<ProductDTO> getProductByBrand(String brand) throws ProductNotFoundException;
	List<ProductDTO> getByCatPriceLess(String category, double price) throws ProductNotFoundException;
 	
	
	

}
