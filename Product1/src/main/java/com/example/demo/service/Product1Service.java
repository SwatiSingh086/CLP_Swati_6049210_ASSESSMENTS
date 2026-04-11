package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.model.Product1;
import com.example.demo.model.Product1DTO;
import com.example.demo.repository.ProductRepository;

@Service
public class Product1Service implements IProduct1Service {
	@Autowired
	ProductRepository repo;
	 public Product1DTO getProductById(int id) {
	        Product1 product = repo.findById(id)
	        		.orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));

	        return convertToDTO(product);
	    }

	  
	    public Product1DTO storeProduct(Product1DTO productDTO) {
	        Product1 product = convertToEntity(productDTO);
	        Product1 savedProduct = repo.save(product);

	        return convertToDTO(savedProduct);
	    }

	 
	    private Product1 convertToEntity(Product1DTO dto) {
	        Product1 product = new Product1();
	        product.setName(dto.getName());
	        product.setPrice(dto.getPrice());
	        return product;
	    }

	   
	    private Product1DTO convertToDTO(Product1 product) {
	        Product1DTO dto = new Product1DTO();
	        dto.setId(product.getId());
	        dto.setName(product.getName());
	        dto.setPrice(product.getPrice());
	        return dto;
	    }
	

}
