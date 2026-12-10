package com.maksio.service.impl;

import com.maksio.domain.Product;
import com.maksio.dto.ProductDto;
import com.maksio.exception.ProductNotFoundException;
import com.maksio.mapper.ProductMapper;
import com.maksio.repository.ProductRepository;
import com.maksio.service.ProductService;
import com.maksio.validator.Validation;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public ProductDto addProduct(Product product) {
        Validation.requireNonNullValue(product, "Product");
        Product savedProduct = productRepository.save(product);
        return ProductMapper.toDto(savedProduct);
    }

    @Override
    public ProductDto getProductById(Long id) {
        Validation.requireNonNullValue(id, "Id");
        Product product = productRepository.findById(id)
            .orElseThrow(() -> new ProductNotFoundException(id));
        return ProductMapper.toDto(product);
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll().stream()
            .map(ProductMapper::toDto)
            .toList();
    }
}
