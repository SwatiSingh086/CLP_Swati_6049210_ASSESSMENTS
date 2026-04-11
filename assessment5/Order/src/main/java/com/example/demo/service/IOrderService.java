package com.example.demo.service;

import com.example.demo.model.OrderRequestDTO;
import com.example.demo.model.OrderResponseDTO;

public interface IOrderService {
	public OrderResponseDTO createOrder(OrderRequestDTO request);

}
