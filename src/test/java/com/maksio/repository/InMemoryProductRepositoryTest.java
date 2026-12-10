package com.maksio.repository;

import com.maksio.domain.Electronics;
import com.maksio.domain.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private static final BigDecimal PRICE = new BigDecimal("100.00");
    private static final int QUANTITY = 5;

    private ProductRepository productRepository;

    @BeforeEach
    void setUp() {
        productRepository = new InMemoryProductRepository();
    }

    @Test
    void shouldAssignFirstIdWhenSavingFirstProduct() {
        // given
        Product product = new Electronics("Mouse", PRICE, QUANTITY);

        // when
        Product saved = productRepository.save(product);

        // then
        assertThat(saved).isSameAs(product);
        assertThat(saved.getId()).isEqualTo(1L);
    }

    @Test
    void shouldAssignNextIdWhenSavingAnotherProduct() {
        // given
        productRepository.save(new Electronics("Mouse", PRICE, QUANTITY));
        Product keyboard = new Electronics("Keyboard", PRICE, QUANTITY);

        // when
        Product saved = productRepository.save(keyboard);

        // then
        assertThat(saved.getId()).isEqualTo(2L);
    }

    @Test
    void shouldNotStoreProductWhenItAlreadyHasId() {
        // given
        Product product = new Electronics("Mouse", PRICE, QUANTITY);
        product.assignId(7L);

        // when
        Throwable thrown = catchThrowable(() -> productRepository.save(product));

        // then
        assertThat(thrown).isInstanceOf(IllegalStateException.class);
        assertThat(productRepository.findAll()).isEmpty();
    }

    @Test
    void shouldNotUseIdWhenSaveFailed() {
        // given
        Product productWithId = new Electronics("Mouse", PRICE, QUANTITY);
        productWithId.assignId(7L);
        catchThrowable(() -> productRepository.save(productWithId));
        Product keyboard = new Electronics("Keyboard", PRICE, QUANTITY);

        // when
        Product saved = productRepository.save(keyboard);

        // then
        assertThat(saved.getId()).isEqualTo(1L);
    }

    @Test
    void shouldFindProductWhenIdExists() {
        // given
        Product product = productRepository.save(new Electronics("Mouse", PRICE, QUANTITY));

        // when
        Optional<Product> result = productRepository.findById(1L);

        // then
        assertThat(result).containsSame(product);
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {
        // given
        productRepository.save(new Electronics("Mouse", PRICE, QUANTITY));

        // when
        Optional<Product> result = productRepository.findById(99L);

        // then
        assertThat(result).isEmpty();
    }

    @Test
    void shouldReturnAllProductsInIdOrder() {
        // given
        Product mouse = productRepository.save(new Electronics("Mouse", PRICE, QUANTITY));
        Product keyboard = productRepository.save(new Electronics("Keyboard", PRICE, QUANTITY));
        Product monitor = productRepository.save(new Electronics("Monitor", PRICE, QUANTITY));

        // when
        List<Product> result = productRepository.findAll();

        // then
        assertThat(result).containsExactly(mouse, keyboard, monitor);
    }

    @Test
    void shouldReturnEmptyListWhenNoProducts() {
        // when
        List<Product> result = productRepository.findAll();

        // then
        assertThat(result).isEmpty();
    }

    @Test
    void shouldNotAllowModifyingReturnedList() {
        // given
        productRepository.save(new Electronics("Mouse", PRICE, QUANTITY));
        List<Product> result = productRepository.findAll();

        // when & then
        assertThatThrownBy(result::clear)
            .isInstanceOf(UnsupportedOperationException.class);
    }
}
