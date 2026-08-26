package com.devskillslearning.service.impl;


import com.devskillslearning.dto.ProductRequest;
import com.devskillslearning.dto.ProductResponse;
import com.devskillslearning.dto.UpdateProduct;
import com.devskillslearning.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public class ProductServiceImpl implements ProductService {

    @Override
    public Page<ProductResponse> getAllProducts(int page, int limit) {
        return null;
    }

    @Override
    public ProductResponse createProduct(ProductRequest product, MultipartFile mainImage, List<MultipartFile> subImages) {
        return null;
    }

    @Override
    public ProductResponse getProductById(Long productId) {
        return null;
    }

    @Override
    public void deleteProduct(Long productId) {

    }

    @Override
    public ProductResponse updateProduct(Long productId, UpdateProduct request, MultipartFile mainImage, List<MultipartFile> subImages) {
        return null;
    }

    @Override
    public Page<ProductResponse> getProductsByCategory(Long categoryId, int page, int limit) {
        return null;
    }

    @Override
    public List<ProductResponse> searchProducts(String query) {
        return List.of();
    }

    @Override
    public List<ProductResponse> semanticSearchProducts(String query) {
        return List.of();
    }

    @Override
    public String generateDescription(String name, String category, String brand) {
        return "";
    }

    @Override
    public byte[] generateImage(String name, String category, String description, String brand) {
        return new byte[0];
    }

}
