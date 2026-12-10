package com.maksio.domain;

import com.maksio.domain.option.Accessory;
import com.maksio.domain.option.Battery;
import com.maksio.domain.option.Color;
import com.maksio.exception.ValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class SmartphoneTest {

    private static final String NAME = "Phone X";
    private static final BigDecimal PRICE = new BigDecimal("1999.00");
    private static final int QUANTITY = 10;
    private static final Set<Color> COLORS = Set.of(Color.BLACK, Color.WHITE);
    private static final Set<Battery> BATTERIES = Set.of(Battery.MAH_2400, Battery.MAH_4000);
    private static final Set<Accessory> ACCESSORIES = Set.of(Accessory.CHARGER, Accessory.CASE);

    @Test
    void shouldCreateSmartphoneWhenDataIsValid() {
        // when
        Smartphone smartphone = new Smartphone(NAME, PRICE, QUANTITY, COLORS, BATTERIES, ACCESSORIES);

        // then
        assertThat(smartphone.getName()).isEqualTo(NAME);
        assertThat(smartphone.getAllowedColors()).containsExactlyInAnyOrder(Color.BLACK, Color.WHITE);
        assertThat(smartphone.getAllowedBatteries()).containsExactlyInAnyOrder(Battery.MAH_2400, Battery.MAH_4000);
        assertThat(smartphone.getAllowedAccessories()).containsExactlyInAnyOrder(Accessory.CHARGER, Accessory.CASE);
    }

    @Test
    void shouldCreateSmartphoneWhenNoAccessoriesAllowed() {
        // when
        Smartphone smartphone = new Smartphone(NAME, PRICE, QUANTITY, COLORS, BATTERIES, Set.of());

        // then
        assertThat(smartphone.getAllowedAccessories()).isEmpty();
    }

    @Test
    void shouldThrowWhenAllowedColorsAreEmpty() {
        // when & then
        assertThatThrownBy(() -> new Smartphone(NAME, PRICE, QUANTITY, Set.of(), BATTERIES, ACCESSORIES))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Allowed colors cannot be empty.");
    }

    @Test
    void shouldThrowWhenAllowedBatteriesAreEmpty() {
        // when & then
        assertThatThrownBy(() -> new Smartphone(NAME, PRICE, QUANTITY, COLORS, Set.of(), ACCESSORIES))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Allowed batteries cannot be empty.");
    }

    @Test
    void shouldThrowWhenAllowedColorsAreNull() {
        // when & then
        assertThatThrownBy(() -> new Smartphone(NAME, PRICE, QUANTITY, null, BATTERIES, ACCESSORIES))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Allowed colors cannot be null.");
    }

    @Test
    void shouldThrowWhenAllowedBatteriesAreNull() {
        // when & then
        assertThatThrownBy(() -> new Smartphone(NAME, PRICE, QUANTITY, COLORS, null, ACCESSORIES))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Allowed batteries cannot be null.");
    }

    @Test
    void shouldThrowWhenAllowedAccessoriesAreNull() {
        // when & then
        assertThatThrownBy(() -> new Smartphone(NAME, PRICE, QUANTITY, COLORS, BATTERIES, null))
                .isInstanceOf(ValidationException.class)
                .hasMessage("Allowed accessories cannot be null.");
    }
}
