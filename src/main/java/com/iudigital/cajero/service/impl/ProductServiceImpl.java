package com.iudigital.cajero.service.impl;

import com.iudigital.cajero.model.Product;
import com.iudigital.cajero.repository.ProductRepository;
import com.iudigital.cajero.service.ProductService;

import java.util.List;

public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getById(int id) {
        return productRepository.findById(id);
    }
}


