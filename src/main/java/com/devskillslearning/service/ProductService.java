package com.devskillslearning.service;


import com.devskillslearning.dto.ProductRequest;
import com.devskillslearning.dto.ProductResponse;
import com.devskillslearning.dto.UpdateProduct;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public interface ProductService {
    Page<ProductResponse> getAllProducts(int page, int limit);

    ProductResponse createProduct(ProductRequest product, MultipartFile mainImage, List<MultipartFile> subImages);

    ProductResponse getProductById(Long productId);

    void deleteProduct(Long productId);

    ProductResponse updateProduct(Long productId, UpdateProduct request, MultipartFile mainImage, List<MultipartFile> subImages);

    Page<ProductResponse> getProductsByCategory(Long categoryId, int page, int limit);

    List<ProductResponse> searchProducts(String query);

    List<ProductResponse> semanticSearchProducts(String query);

    String generateDescription(String name, String category, String brand);

    byte[] generateImage(String name, String category, String description, String brand);
}
