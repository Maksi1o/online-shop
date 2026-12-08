package com.maksio.domain.option;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Getter
@RequiredArgsConstructor
public enum Battery {
    MAH_2400(2400, BigDecimal.ZERO),
    MAH_3000(3000, new BigDecimal("300")),
    MAH_4000(4000, new BigDecimal("6000"));

    private final int capacity;
    private final BigDecimal surcharge;
}
