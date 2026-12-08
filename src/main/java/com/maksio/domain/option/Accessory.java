package com.maksio.domain.option;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Getter
@RequiredArgsConstructor
public enum Accessory {
    SCREEN_PROTECTOR(BigDecimal.ZERO),
    CHARGER(new BigDecimal("100")),
    CASE(new BigDecimal("150")),
    CAR_HOLDER(new BigDecimal("300"));

    private final BigDecimal price;
}
