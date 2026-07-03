package com.sales.savvy.service;

import com.sales.savvy.entity.Category;
import com.sales.savvy.entity.Product;
import com.sales.savvy.entity.ProductImage;
import com.sales.savvy.repository.CategoryRepository;
import com.sales.savvy.repository.ProductImageRepository;
import com.sales.savvy.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private ProductImageRepository productImageRepository;
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Product> getProductsByCategory(String categoryName) {
        if (categoryName != null && !categoryName.trim().isEmpty()) {
            String trimmedName = categoryName.trim();
            Optional<Category> categoryOpt = categoryRepository.findByCategoryNameIgnoreCase(trimmedName);
            if (categoryOpt.isPresent()) {
                Category category = categoryOpt.get();
                return productRepository.findByCategory_CategoryId(category.getCategoryId());
            } else {
                throw new RuntimeException("Category not found: " + trimmedName);
            }
        } else {
            return productRepository.findAll();
        }
    }

    public List<String> getProductImages(Integer productId) {
        List<ProductImage> productImages = productImageRepository.findByProduct_ProductId(productId);
        List<String> imageUrls = new ArrayList<>();
        for (ProductImage image : productImages) {
            imageUrls.add(image.getImageUrl());
        }
        return imageUrls;
    }
}