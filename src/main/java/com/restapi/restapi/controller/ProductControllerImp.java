package com.restapi.restapi.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.restapi.restapi.module.Product;
import com.restapi.restapi.service.ProductService;

@RestController
public class ProductControllerImp implements ProductController {

    @Autowired
    private ProductService service;

    @Override
    @GetMapping("/product/{name}")
    public ResponseEntity<Product> getProduct(@PathVariable("name") String name) {

        Product product = service.getProduct(name);

        try {
            if (product.getId() == 0) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        }

        return ResponseEntity.of(Optional.of(product));

    }

    @Override
    @GetMapping("products")
    public ResponseEntity<List<Product>> getAllProducts() {

        List<Product> products = service.getAllProducts();
        try {
            if (products.size() == 0) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        } catch (Exception e) {

            ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.of(Optional.of(products));
    }

    @Override
    @PostMapping("/product")
    public ResponseEntity<Product> productAdd(@RequestBody Product product) {

        Product product2;
        try {

            product2 = service.productAdd(product);

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.of(Optional.of(product2));

    }

    @Override
    @PutMapping("/product/{name}")
    public ResponseEntity<Product> updateProduct(@RequestBody Product product, @PathVariable("name") String name) {

        Product product2;
        try {
            product2 = service.updateProduct(product, name);
            if (product2.getId() == 0) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.of(Optional.of(product2));

    }

    @Override
    @DeleteMapping("/product/{name}")
    public void productDelete(@PathVariable("name") String name) {
        service.productDelete(name);
    }

    @Override
    @DeleteMapping("/product")
    public void deleteAllProduct() {
        service.deleteAllProduct();
    }

}
