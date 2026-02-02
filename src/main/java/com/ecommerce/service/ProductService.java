package com.ecommerce.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.customexception.NullProductException;
import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProductService {

    private ProductRepository productRepository;

    @Autowired
    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product findProduct(Long id) {
        if (id == null)
            return null;
        try {
            return productRepository.getReferenceById(id);
        } catch (EntityNotFoundException e) {
            return null;
        }
    }

    public List<Product> findAllProducts() {
        return productRepository.findAll();
    }

    public Product addProduct(Product product) {
        if (product == null) {
            throw new NullProductException("product can't be null");
        }
        return productRepository.save(product);
    }

    public Product updateProduct(Product product) {
        if (product == null) {
            throw new NullProductException("product can't be null");
        }
        return productRepository.save(product);
    }

    public Boolean removeProduct(Long id) {
        if (id == null)
            return false;
        productRepository.deleteById(id);
        return true;
    }
}
