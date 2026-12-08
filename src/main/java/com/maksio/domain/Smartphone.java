package com.maksio.domain;

import com.maksio.domain.option.Accessory;
import com.maksio.domain.option.Battery;
import com.maksio.domain.option.Color;
import com.maksio.validator.Validation;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.Set;

@Getter
public final class Smartphone extends Product {
    private final Set<Color> allowedColors;
    private final Set<Battery> allowedBatteries;
    private final Set<Accessory> allowedAccessories;

    public Smartphone(String name, BigDecimal price, int availableQuantity,
                      Set<Color> allowedColors, Set<Battery> allowedBatteries, Set<Accessory> allowedAccessories) {
        super(name, price, availableQuantity);
        this.allowedColors = Set.copyOf(Validation.requireNotEmpty(allowedColors, "Allowed colors"));
        this.allowedBatteries = Set.copyOf(Validation.requireNotEmpty(allowedBatteries, "Allowed batteries"));
        this.allowedAccessories = Set.copyOf(Validation.requireNonNullValue(allowedAccessories, "Allowed accessories"));
    }
}
