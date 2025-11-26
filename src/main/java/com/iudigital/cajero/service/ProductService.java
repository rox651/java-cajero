package com.iudigital.cajero.service;

import com.iudigital.cajero.model.Product;

import java.util.List;

public interface ProductService {

    List<Product> getAllProducts();

    Product getById(int id);
}


