package com.maksio.service.impl;

import com.maksio.domain.Electronics;
import com.maksio.domain.Product;
import com.maksio.dto.ProductDto;
import com.maksio.exception.ProductNotFoundException;
import com.maksio.repository.InMemoryProductRepository;
import com.maksio.repository.ProductRepository;
import com.maksio.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductServiceImplIT {

    private static final BigDecimal PRICE = new BigDecimal("100.00");
    private static final int QUANTITY = 5;

    private ProductRepository productRepository;
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productRepository = new InMemoryProductRepository();
        productService = new ProductServiceImpl(productRepository);
    }

    @Test
    void shouldStoreProductInRepositoryWhenAddingProduct() {
        // given
        Product product = new Electronics("Mouse", PRICE, QUANTITY);

        // when
        ProductDto result = productService.addProduct(product);

        // then
        assertThat(result).isEqualTo(new ProductDto(1L, "Mouse", PRICE, QUANTITY));
        assertThat(productRepository.findById(1L)).containsSame(product);
    }

    @Test
    void shouldReturnProductWhenItWasSavedBefore() {
        // given
        productRepository.save(new Electronics("Mouse", PRICE, QUANTITY));
        productRepository.save(new Electronics("Keyboard", PRICE, QUANTITY));

        // when
        ProductDto result = productService.getProductById(2L);

        // then
        assertThat(result).isEqualTo(new ProductDto(2L, "Keyboard", PRICE, QUANTITY));
    }

    @Test
    void shouldThrowWhenProductWasNeverSaved() {
        // given
        productRepository.save(new Electronics("Mouse", PRICE, QUANTITY));

        // when & then
        assertThatThrownBy(() -> productService.getProductById(5L))
            .isInstanceOf(ProductNotFoundException.class)
            .hasMessage("Product with id 5 not found.");
    }

    @Test
    void shouldReturnAllSavedProductsInIdOrder() {
        // given
        productRepository.save(new Electronics("Mouse", PRICE, QUANTITY));
        productRepository.save(new Electronics("Keyboard", PRICE, QUANTITY));

        // when
        List<ProductDto> result = productService.getAllProducts();

        // then
        assertThat(result).extracting(ProductDto::name)
            .containsExactly("Mouse", "Keyboard");
    }
}
