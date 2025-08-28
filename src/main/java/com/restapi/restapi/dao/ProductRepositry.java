package com.restapi.restapi.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.restapi.restapi.module.Product;

import jakarta.transaction.Transactional;

@Repository
@Transactional
public interface ProductRepositry extends CrudRepository<Product, Integer> {

    Product findByName(String name);

    void deleteByName(String name);
}
