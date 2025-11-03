package com.jeet.ActuatorAndProfiling.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jeet.ActuatorAndProfiling.model.Product;
import com.jeet.ActuatorAndProfiling.repository.ProductRepository;

import jakarta.validation.Valid;

@Service
public class ProductService {
	
	@Autowired
	ProductRepository repo;

	public Product addProduct(@Valid Product product) {
		return repo.save(product);
	}

}
