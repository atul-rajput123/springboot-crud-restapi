package com.restapi.restapi.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.restapi.restapi.module.Product;

public interface ProductController {

    ResponseEntity<Product> getProduct(String name);

    ResponseEntity<Product> productAdd(Product product);

    ResponseEntity<List<Product>> getAllProducts();

    ResponseEntity<Product> updateProduct(Product product, String name);

    void productDelete(String name);

    void deleteAllProduct();

}
