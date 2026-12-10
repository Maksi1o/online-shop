package com.maksio.service;

import com.maksio.domain.Product;
import com.maksio.dto.ProductDto;

import java.util.List;

public interface ProductService {
    ProductDto addProduct(Product product);

    ProductDto getProductById(Long id);

    List<ProductDto> getAllProducts();
}
