package com.maksio.domain;

import com.maksio.validator.Validation;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public abstract sealed class Product permits Computer, Smartphone, Electronics {
    private final String name;
    private final BigDecimal price;
    private int availableQuantity;
    private Long id;

    protected Product(String name, BigDecimal price, int availableQuantity) {
        this.name = Validation.requireNotBlank(name, "Name");
        this.price = Validation.requireNonNegative(price, "Price");
        this.availableQuantity = Validation.requireNonNegative(availableQuantity, "Available quantity");
    }

    public void assignId(Long id) {
        if (this.id != null) {
            throw new IllegalStateException("Id already assigned.");
        }
        this.id = Validation.requireNonNullValue(id, "Id");
    }
}
