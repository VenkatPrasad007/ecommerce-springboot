package com.ecommerce.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.model.Product;
import com.ecommerce.service.ProductService;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;




@RestController
public class MainController {

    private ProductService productService;

    @Autowired
    public MainController(ProductService productService){
        this.productService = productService;
    }

    //fetching single product
    @GetMapping("/product/{id}")
    public Product findProduct(@PathVariable Long id){
        return productService.findProduct(id);
    }

    //fetching all the products
    @GetMapping("/products")
    public List<Product> findAllProducts() {
        return productService.findAllProducts();
    }

    //adding new product
    @PostMapping("/product")
    public Product postMethodName(@RequestBody Product product) {
        return productService.addProduct(product);
    }
    
    //updating the product
    @PutMapping("/product")
    public Product updateProduct(@RequestBody Product product) {
        return productService.updateProduct(product);
    }
    
    //delete product
    @DeleteMapping("/product")
    public String deleteProduct(@PathVariable Long id){
        if(productService.removeProduct(id)){
            return "product deleted successfully";
        }
        return "product not deleted";
    }
}
