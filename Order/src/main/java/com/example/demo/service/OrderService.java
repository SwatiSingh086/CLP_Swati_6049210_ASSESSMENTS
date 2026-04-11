package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.exception.ProductNotFoundException;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.model.OrderRequestDTO;
import com.example.demo.model.OrderResponseDTO;
import com.example.demo.model.Product1DTO;
import com.example.demo.model.UserDTO;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@Service
public class OrderService implements IOrderService {

    @Autowired
    private RestTemplate rt;

    private static int orderCounter = 5000;

    @Override
    @CircuitBreaker(name = "orderService", fallbackMethod = "fallbackOrder")
    public OrderResponseDTO createOrder(OrderRequestDTO request) {

        UserDTO user = rt.getForObject(
                "http://USER-SERVICE/users/" + request.getUserId(),
                UserDTO.class
        );

        Product1DTO product = rt.getForObject(
                "http://PRODUCT-SERVICE/products/" + request.getProductId(),
                Product1DTO.class
        );

        if (user == null) {
            throw new UserNotFoundException("User not found with id: " + request.getUserId());
        }

        if (product == null) {
            throw new ProductNotFoundException("Product not found with id: " + request.getProductId());
        }

        OrderResponseDTO response = new OrderResponseDTO();

        response.setOrderId(++orderCounter);
        response.setUserName(user.getName());
        response.setProductName(product.getName());
        response.setQuantity(request.getQuantity());
        response.setTotalPrice(product.getPrice() * request.getQuantity());

        return response;
    }

    public OrderResponseDTO fallbackOrder(OrderRequestDTO request, Exception ex) {

        OrderResponseDTO response = new OrderResponseDTO();

        response.setOrderId(-1);
        response.setUserName("Unavailable");
        response.setProductName("Unavailable");
        response.setQuantity(request.getQuantity());
        response.setTotalPrice(0);

        return response;
    }
}