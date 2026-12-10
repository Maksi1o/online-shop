package com.maksio.service.impl;

import com.maksio.domain.Electronics;
import com.maksio.domain.Product;
import com.maksio.dto.ProductDto;
import com.maksio.exception.ProductNotFoundException;
import com.maksio.exception.ValidationException;
import com.maksio.repository.ProductRepository;
import com.maksio.service.ProductService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceImplTest {

    private static final BigDecimal PRICE = new BigDecimal("100.00");
    private static final int QUANTITY = 5;

    @Mock
    private ProductRepository productRepository;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductServiceImpl(productRepository);
    }

    @Test
    void shouldSaveProductAndReturnDtoWhenAddingProduct() {
        // given
        Product product = new Electronics("Mouse", PRICE, QUANTITY);
        Product savedProduct = new Electronics("Mouse", PRICE, QUANTITY);
        savedProduct.assignId(1L);
        when(productRepository.save(product)).thenReturn(savedProduct);

        // when
        ProductDto result = productService.addProduct(product);

        // then
        assertThat(result).isEqualTo(new ProductDto(1L, "Mouse", PRICE, QUANTITY));
        verify(productRepository).save(product);
    }

    @Test
    void shouldThrowAndNotSaveWhenAddedProductIsNull() {
        // when
        Throwable thrown = catchThrowable(() -> productService.addProduct(null));

        // then
        assertThat(thrown)
            .isInstanceOf(ValidationException.class)
            .hasMessage("Product cannot be null.");
        verify(productRepository, never()).save(any());
    }

    @Test
    void shouldReturnDtoWhenProductExists() {
        // given
        Product product = new Electronics("Mouse", PRICE, QUANTITY);
        product.assignId(2L);
        when(productRepository.findById(2L)).thenReturn(Optional.of(product));

        // when
        ProductDto result = productService.getProductById(2L);

        // then
        assertThat(result).isEqualTo(new ProductDto(2L, "Mouse", PRICE, QUANTITY));
    }

    @Test
    void shouldThrowWhenProductDoesNotExist() {
        // given
        when(productRepository.findById(99L)).thenReturn(Optional.empty());

        // when
        Throwable thrown = catchThrowable(() -> productService.getProductById(99L));

        // then
        assertThat(thrown)
            .isInstanceOf(ProductNotFoundException.class)
            .hasMessage("Product with id 99 not found.");
    }

    @Test
    void shouldThrowAndNotSearchWhenIdIsNull() {
        // when
        Throwable thrown = catchThrowable(() -> productService.getProductById(null));

        // then
        assertThat(thrown)
            .isInstanceOf(ValidationException.class)
            .hasMessage("Id cannot be null.");
        verify(productRepository, never()).findById(anyLong());
    }

    @Test
    void shouldReturnDtosOfAllProducts() {
        // given
        Product mouse = new Electronics("Mouse", PRICE, QUANTITY);
        mouse.assignId(1L);
        Product keyboard = new Electronics("Keyboard", PRICE, QUANTITY);
        keyboard.assignId(2L);
        when(productRepository.findAll()).thenReturn(List.of(mouse, keyboard));

        // when
        List<ProductDto> result = productService.getAllProducts();

        // then
        assertThat(result).containsExactly(
            new ProductDto(1L, "Mouse", PRICE, QUANTITY),
            new ProductDto(2L, "Keyboard", PRICE, QUANTITY)
        );
    }

    @Test
    void shouldReturnEmptyListWhenNoProducts() {
        // given
        when(productRepository.findAll()).thenReturn(List.of());

        // when
        List<ProductDto> result = productService.getAllProducts();

        // then
        assertThat(result).isEmpty();
    }
}
