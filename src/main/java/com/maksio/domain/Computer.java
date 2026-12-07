package com.maksio.domain;

import java.math.BigDecimal;

public final class Computer extends Product {
    public Computer(String name, BigDecimal price, int availableQuantity) {
        super(name, price, availableQuantity);
    }
}
