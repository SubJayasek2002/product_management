package com.example.productmanagement.service.impl;

import com.example.productmanagement.dto.ProductDTO;
import com.example.productmanagement.model.Product;
import com.example.productmanagement.repository.ProductRepository;
import com.example.productmanagement.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
@Service
public class ProductServiceImpl implements ProductService{
    @Autowired
    private ProductRepository productRepository;

    @Override
    public Product addProduct(ProductDTO productDTO) {
        Product product = new Product(
                productDTO.getProductName(),
                productDTO.getCategory(),
                productDTO.getPrice(),
                productDTO.getQuantity()
        );
        return productRepository.save(product);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public List<Product> searchProducts(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }

    @Override
    @Transactional
    public void deleteByProductName(String name) {
        Optional<Product> existingProduct = productRepository.findByProductNameIgnoreCase(name);
        if (existingProduct.isPresent()) {
            productRepository.deleteByProductNameIgnoreCase(name);
        } else {
            throw new RuntimeException("Product not found with name: " + name);
        }
    }

}
