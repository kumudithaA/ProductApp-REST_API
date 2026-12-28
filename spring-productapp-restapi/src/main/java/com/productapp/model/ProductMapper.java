package com.productapp.model;

import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

	public Product convertToEntity(ProductDTO dto) {
		
		Product product = new Product();
		product.setProductId(dto.getProductId());
		product.setProductName(dto.getProductName());
		product.setBrand(dto.getBrand());
		product.setCategory(dto.getCategory());
		product.setPrice(dto.getPrice());
		
		return product;

	}

	public ProductDTO convertToDTO(Product product) {

		ProductDTO dto = new ProductDTO();
		dto.setProductId(product.getProductId());
		dto.setProductName(product.getProductName());
		dto.setBrand(product.getBrand());
		dto.setCategory(product.getCategory());
		dto.setPrice(product.getPrice());
		
		return dto;
	}

}
