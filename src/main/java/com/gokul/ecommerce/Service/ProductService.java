package com.gokul.ecommerce.Service;

import com.gokul.ecommerce.Model.Products;
import com.gokul.ecommerce.Repo.ProductRepo;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private static final Logger logger= LoggerFactory.getLogger(ProductService.class);
    @Autowired
    ProductRepo productRepo;

    public List<Products> getAllProductService() {
        logger.info("fetched products from database");
        System.out.println("HI");
        return productRepo.findAll();


    }

    public void postProductService(Products product) {
        logger.info("posted product into database");
        productRepo.save(product);
    }
}
