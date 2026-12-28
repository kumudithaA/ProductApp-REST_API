package com.productapp.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.productapp.exception.ProductNotFoundException;
import com.productapp.model.Product;
import com.productapp.model.ProductDTO;
import com.productapp.model.ProductMapper;
import com.productapp.repository.IProductRepository;

@Service
public class PrductServiceImpl implements IProductService {

	@Autowired
	private IProductRepository productRepository;

	@Autowired
	private ProductMapper mapper;

	@Override
	public void addProduct(ProductDTO productDTO) {
		Product product = mapper.convertToEntity(productDTO);
		productRepository.save(product);
	}

	@Override
	public void updateProduct(ProductDTO productDTO) {
		Product product = mapper.convertToEntity(productDTO);
		productRepository.save(product);

	}

	@Override
	public void deleteProduct(int productId) {
		productRepository.deleteById(productId);

	}

	@Override
	public List<ProductDTO> getAllProduct() {
		List<Product> list = productRepository.findAll();	
		return 	convertToDTOList(list);
	}

	@Override
	public ProductDTO getById(int productId) {
		Optional<Product> productOpt = productRepository.findById(productId);
		if (productOpt.isPresent())
			return mapper.convertToDTO(productOpt.get());
		return null;

	}



	@Override
	public List<ProductDTO> getByBrand(String brand) {
		List<Product> productList = productRepository.findByBrand(brand);
	    List<ProductDTO> productDTOs = convertToDTOList(productList);
	    
	    if (productDTOs.isEmpty())
			throw new ProductNotFoundException("Products with this brand "+brand+" were not found..!");
		return productDTOs; 
	}

	@Override
	public List<ProductDTO> getByBrandNameContains(String brand, String name) {
		List<Product> productList = productRepository.readByBrandAndProductNameContaining(brand, name);
	    List<ProductDTO> productDTOs = convertToDTOList(productList);
	    if (productDTOs.isEmpty())
			throw new ProductNotFoundException("Products with this brand = "+brand+" and name = "+name +" were not found..!");
		return productDTOs;
	}

	@Override
	public List<ProductDTO> getByCat(String category) {
		List<Product> productList = productRepository.getByCat(category);
	    List<ProductDTO> productDTOs = convertToDTOList(productList);
	    if (productDTOs.isEmpty())
			throw new ProductNotFoundException("Products with this category = "+category+" were not found..!");
		return productDTOs;
	}

	@Override
	public List<ProductDTO> getByBrandPriceLess(String brand, double price) {
		List<Product> productList = productRepository.getByBrandPriceLess(brand, price);
	    List<ProductDTO> productDTOs = convertToDTOList(productList);
	    if (productDTOs.isEmpty())
			throw new ProductNotFoundException("Products with this brand = "+brand+" and price = "+price +" were not found..!");
		return productDTOs;
	}

	@Override
	public List<ProductDTO> getByLesserPrice(double price) {
		List<Product> productList = productRepository.getByLesserPrice(price);
	    List<ProductDTO> productDTOs = convertToDTOList(productList);
	    if (productDTOs.isEmpty())
			throw new ProductNotFoundException("Products less than this price = "+price +" were not found..!");
		return productDTOs;
	}

	@Override
	public List<ProductDTO> getByCategoryName(String category, String productName) {
		List<Product> productList = productRepository.getByCategoryName(category, "%"+productName+"%");
	    List<ProductDTO> productDTOs = convertToDTOList(productList);
	    if (productDTOs.isEmpty())
			throw new ProductNotFoundException("Products were not found..!");
		return productDTOs;
	}

	@Override
	public List<ProductDTO> getProductByBrand(String brand) {
		List<Product> productList = productRepository.getProductByBrand(brand);
	    List<ProductDTO> productDTOs = convertToDTOList(productList);
	    if (productDTOs.isEmpty())
			throw new ProductNotFoundException("Products were not found..!");
		return productDTOs;
	}

	@Override
	public List<ProductDTO> getByCatPriceLess(String category, double price) {
		List<Product> productList = productRepository.getByCatPriceLess(category, price);
	    List<ProductDTO> productDTOs = convertToDTOList(productList);
	    if (productDTOs.isEmpty())
			throw new ProductNotFoundException("Products were not found..!");
		return productDTOs;
	}
	
	private List<ProductDTO> convertToDTOList(List<Product> products) {
		List<ProductDTO> productDTOs = products.stream().map(product -> mapper.convertToDTO(product))
				.collect(Collectors.toList());
		
		return productDTOs;

	}

}
