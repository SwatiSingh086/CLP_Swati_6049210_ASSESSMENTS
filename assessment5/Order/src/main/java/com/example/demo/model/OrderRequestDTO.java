package com.example.demo.model;

import jakarta.validation.constraints.Min;

public class OrderRequestDTO {

    private int userId;
    private int productId;

    @Min(value = 1, message = "Quantity must be greater than 0")
    private int quantity;

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

    
}
