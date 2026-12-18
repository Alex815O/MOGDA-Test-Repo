package com.mogda.coffeeshop.domain;

import java.math.BigDecimal;

public enum Size {

    SMALL(new BigDecimal("0.90")),
    MEDIUM(new BigDecimal("1.00")),
    LARGE(new BigDecimal("1.25"));

    private final BigDecimal priceMultiplier;

    Size(BigDecimal priceMultiplier) {
        this.priceMultiplier = priceMultiplier;
    }

    public BigDecimal getPriceMultiplier() {
        return priceMultiplier;
    }
}
