package com.devthenext.SimpleWebApplication.controller;

import com.devthenext.SimpleWebApplication.models.Product;
import com.devthenext.SimpleWebApplication.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {

    @Autowired
    ProductService service;

    @GetMapping("/products")
    public List<Product> getProduct(){
        return  service.getProduct();
    }

    @GetMapping("/products/{prodId}")
    public Product getProductById(@PathVariable int prodId){
        return  service.getProductById(prodId);
    }

    @PostMapping("/add/product")
    public  void addProduct(@RequestBody Product product){
         service.addProduct(product);
    }

    @PutMapping("/update/product")
    public  void  updateProduct(@RequestBody Product product){
        service.udpateProduct(product);
    }


    @DeleteMapping("/delete/product/{prodId}")
    public  void  deleteProduct(@PathVariable int prodId){
        service.deleteProduct(prodId);
    }

}
