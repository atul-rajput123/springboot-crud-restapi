package com.restapi.restapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.restapi.restapi.dao.ProductRepositry;
import com.restapi.restapi.module.Product;

@Service
public class ProductServiceImp implements ProductService {

    @Autowired
    private ProductRepositry repositry;

    @Override
    public Product getProduct(String name) {

        return repositry.findByName(name);
    }

    @Override
    public Product productAdd(Product product) {

        return repositry.save(product);

    }

    @Override
    public List<Product> getAllProducts() {
        return (List<Product>) repositry.findAll();

    }

    @Override
    public Product updateProduct(Product product, String name) {
        return repositry.save(product);
    }

    @Override
    public void productDelete(String name) {

        repositry.deleteByName(name);
    }

    @Override
    public void deleteAllProduct() {
        repositry.deleteAll();
    }

}
