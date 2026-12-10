package com.maksio.validator;

import com.maksio.exception.ValidationException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ValidationTest {

    private static final String FIELD_NAME = "Field";

    @Test
    void shouldReturnValueWhenNotBlank() {
        // given
        String value = "Laptop";

        // when
        String result = Validation.requireNotBlank(value, FIELD_NAME);

        // then
        assertThat(result).isEqualTo("Laptop");
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t"})
    void shouldThrowWhenBlank(String value) {
        // when & then
        assertThatThrownBy(() -> Validation.requireNotBlank(value, FIELD_NAME))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Field cannot be blank.");
    }

    @ParameterizedTest
    @ValueSource(strings = {"0.00", "0.01", "999.99"})
    void shouldReturnValueWhenBigDecimalIsNotNegative(String value) {
        // given
        BigDecimal amount = new BigDecimal(value);

        // when
        BigDecimal result = Validation.requireNonNegative(amount, FIELD_NAME);

        // then
        assertThat(result).isEqualTo(amount);
    }

    @Test
    void shouldThrowWhenBigDecimalIsNegative() {
        // given
        BigDecimal amount = new BigDecimal("-0.01");

        // when & then
        assertThatThrownBy(() -> Validation.requireNonNegative(amount, FIELD_NAME))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Field cannot be null or negative.");
    }

    @Test
    void shouldThrowWhenBigDecimalIsNull() {
        // when & then
        assertThatThrownBy(() -> Validation.requireNonNegative((BigDecimal) null, FIELD_NAME))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Field cannot be null or negative.");
    }

    @ParameterizedTest
    @ValueSource(ints = {0, 1, 100})
    void shouldReturnValueWhenIntIsNotNegative(int value) {
        // when
        int result = Validation.requireNonNegative(value, FIELD_NAME);

        // then
        assertThat(result).isEqualTo(value);
    }

    @Test
    void shouldThrowWhenIntIsNegative() {
        // when & then
        assertThatThrownBy(() -> Validation.requireNonNegative(-1, FIELD_NAME))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Field cannot be negative.");
    }

    @Test
    void shouldReturnSameObjectWhenNotNull() {
        // given
        Object value = new Object();

        // when
        Object result = Validation.requireNonNullValue(value, FIELD_NAME);

        // then
        assertThat(result).isSameAs(value);
    }

    @Test
    void shouldThrowWhenValueIsNull() {
        // when & then
        assertThatThrownBy(() -> Validation.requireNonNullValue(null, FIELD_NAME))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Field cannot be null.");
    }

    @Test
    void shouldReturnSameSetWhenNotEmpty() {
        // given
        Set<String> values = Set.of("A", "B");

        // when
        Set<String> result = Validation.requireNotEmpty(values, FIELD_NAME);

        // then
        assertThat(result).isSameAs(values);
    }

    @Test
    void shouldThrowWhenSetIsEmpty() {
        // given
        Set<String> values = new HashSet<>();

        // when & then
        assertThatThrownBy(() -> Validation.requireNotEmpty(values, FIELD_NAME))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Field cannot be empty.");
    }

    @Test
    void shouldThrowWhenSetIsNull() {
        // when & then
        assertThatThrownBy(() -> Validation.requireNotEmpty(null, FIELD_NAME))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Field cannot be null.");
    }
}
