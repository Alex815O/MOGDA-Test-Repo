package com.mogda.coffeeshop.domain;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Coffee implements MenuItem {

    private final String id;
    private final String name;
    private final String description;
    private final BigDecimal basePrice;
    private final Size size;

    public Coffee(String id, String name, String description, BigDecimal basePrice, Size size) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.basePrice = basePrice;
        this.size = size;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return description;
    }

    public BigDecimal getBasePrice() {
        return basePrice;
    }

    public Size getSize() {
        return size;
    }

    @Override
    public BigDecimal getPrice() {
        return basePrice.multiply(size.getPriceMultiplier()).setScale(2, RoundingMode.HALF_UP);
    }

    public Coffee withSize(Size newSize) {
        return new Coffee(id, name, description, basePrice, newSize);
    }
}
