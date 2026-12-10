package com.maksio.mapper;

import com.maksio.domain.Electronics;
import com.maksio.dto.ProductDto;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ProductMapperTest {

    @Test
    void shouldMapAllFieldsWhenProductIsGiven() {
        // given
        Electronics product = new Electronics("Mouse", new BigDecimal("99.99"), 4);
        product.assignId(3L);

        // when
        ProductDto result = ProductMapper.toDto(product);

        // then
        assertThat(result).isEqualTo(new ProductDto(3L, "Mouse", new BigDecimal("99.99"), 4));
    }

    @Test
    void shouldThrowWhenProductIsNull() {
        // when & then
        assertThatThrownBy(() -> ProductMapper.toDto(null))
            .isInstanceOf(NullPointerException.class)
            .hasMessage("Product cannot be null.");
    }
}
