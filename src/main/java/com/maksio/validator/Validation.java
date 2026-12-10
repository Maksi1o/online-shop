package com.maksio.validator;

import com.maksio.exception.ValidationException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Set;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class Validation {
    public static String requireNotBlank(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new ValidationException(fieldName, "cannot be blank");
        }
        return value;
    }

    public static BigDecimal requireNonNegative(BigDecimal value, String fieldName) {
        if (value == null || value.signum() < 0) {
            throw new ValidationException(fieldName, "cannot be null or negative");
        }
        return value;
    }

    public static int requireNonNegative(int value, String fieldName) {
        if (value < 0) {
            throw new ValidationException(fieldName, "cannot be negative");
        }
        return value;
    }

    public static <T> T requireNonNullValue(T value, String fieldName) {
        if (value == null) {
            throw new ValidationException(fieldName, "cannot be null");
        }
        return value;
    }

    public static <T> Set<T> requireNotEmpty(Set<T> value, String fieldName) {
        requireNonNullValue(value, fieldName);
        if (value.isEmpty()) {
            throw new ValidationException(fieldName, "cannot be empty");
        }
        return value;
    }
}
