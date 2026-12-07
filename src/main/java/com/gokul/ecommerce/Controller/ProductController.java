package com.gokul.ecommerce.Controller;

import com.gokul.ecommerce.Model.Products;
import com.gokul.ecommerce.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/product")
public class ProductController {

    @Autowired
    ProductService productService;
    @GetMapping
    public List<Products> getAllProduct(){
        return productService.getAllProductService();
    }

    @PostMapping
    public ResponseEntity postProduct(@RequestBody Products product){
        productService.postProductService(product);
        System.out.println("Hello im feature branch");
        return ResponseEntity.status(HttpStatus.CREATED).body("product POSTED successfully");
    }

}
