package com.maksio.repository;

import com.maksio.domain.Product;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;

public class InMemoryProductRepository implements ProductRepository {
    private final Map<Long, Product> products = new TreeMap<>();
    private long idCounter = 1L;


    @Override
    public Product save(Product product) {
        product.assignId(idCounter);
        products.put(idCounter, product);
        idCounter++;
        return product;
    }

    @Override
    public Optional<Product> findById(Long id) {
        return Optional.ofNullable(products.get(id));
    }

    @Override
    public List<Product> findAll() {
        return List.copyOf(products.values());
    }
}
