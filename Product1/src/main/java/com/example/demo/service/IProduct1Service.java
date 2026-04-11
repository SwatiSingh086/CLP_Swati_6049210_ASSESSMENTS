package com.example.demo.service;

import com.example.demo.model.Product1DTO;

public interface IProduct1Service {
	public Product1DTO getProductById(int id);
	public Product1DTO storeProduct(Product1DTO productDTO);
}
