package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Product1DTO;
import com.example.demo.service.Product1Service;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class Product1Controller {

    @Autowired
    private Product1Service service;

    @GetMapping("/{id}")
    public Product1DTO getProductById(@PathVariable int id) {
        return service.getProductById(id);
    }

   
    @PostMapping
    public Product1DTO createProduct(@Valid @RequestBody Product1DTO productDTO) {
        return service.storeProduct(productDTO);
    }
}