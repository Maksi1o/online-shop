package com.maksio.domain;

import com.maksio.exception.ValidationException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.catchThrowable;

class ElectronicsTest {

    private static final String NAME = "Headphones";
    private static final BigDecimal PRICE = new BigDecimal("199.99");
    private static final int QUANTITY = 5;

    @Test
    void shouldCreateElectronicsWhenDataIsValid() {
        // when
        Electronics electronics = new Electronics(NAME, PRICE, QUANTITY);

        // then
        assertThat(electronics.getName()).isEqualTo(NAME);
        assertThat(electronics.getPrice()).isEqualTo(PRICE);
        assertThat(electronics.getAvailableQuantity()).isEqualTo(QUANTITY);
        assertThat(electronics.getId()).isNull();
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void shouldThrowWhenNameIsBlank(String name) {
        // when & then
        assertThatThrownBy(() -> new Electronics(name, PRICE, QUANTITY))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Name cannot be blank.");
    }

    @Test
    void shouldThrowWhenPriceIsNegative() {
        // given
        BigDecimal negativePrice = new BigDecimal("-0.01");

        // when & then
        assertThatThrownBy(() -> new Electronics(NAME, negativePrice, QUANTITY))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Price cannot be null or negative.");
    }

    @Test
    void shouldThrowWhenQuantityIsNegative() {
        // when & then
        assertThatThrownBy(() -> new Electronics(NAME, PRICE, -1))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Available quantity cannot be negative.");
    }

    @Test
    void shouldAssignIdWhenIdNotAssignedYet() {
        // given
        Electronics electronics = new Electronics(NAME, PRICE, QUANTITY);

        // when
        electronics.assignId(1L);

        // then
        assertThat(electronics.getId()).isEqualTo(1L);
    }

    @Test
    void shouldThrowAndKeepOldIdWhenIdAlreadyAssigned() {
        // given
        Electronics electronics = new Electronics(NAME, PRICE, QUANTITY);
        electronics.assignId(1L);

        // when
        Throwable thrown = catchThrowable(() -> electronics.assignId(2L));

        // then
        assertThat(thrown)
                .isInstanceOf(IllegalStateException.class)
                .hasMessage("Id already assigned.");
        assertThat(electronics.getId()).isEqualTo(1L);
    }

    @Test
    void shouldThrowAndKeepIdEmptyWhenAssignedIdIsNull() {
        // given
        Electronics electronics = new Electronics(NAME, PRICE, QUANTITY);

        // when
        Throwable thrown = catchThrowable(() -> electronics.assignId(null));

        // then
        assertThat(thrown)
                .isInstanceOf(ValidationException.class)
                .hasMessage("Id cannot be null.");
        assertThat(electronics.getId()).isNull();
    }
}
