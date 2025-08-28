package com.restapi.restapi.service;

import com.restapi.restapi.module.Product;
import java.util.*;

public interface ProductService {

    Product getProduct(String name);

    Product productAdd(Product product);

    List<Product> getAllProducts();

    Product updateProduct(Product product, String name);

    void productDelete(String name);

    void deleteAllProduct();

}