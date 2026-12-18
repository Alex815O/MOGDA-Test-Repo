package com.mogda.coffeeshop.domain;

import java.math.BigDecimal;

public class Pastry implements MenuItem {

    private final String id;
    private final String name;
    private final String description;
    private final BigDecimal price;

    public Pastry(String id, String name, String description, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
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

    @Override
    public BigDecimal getPrice() {
        return price;
    }
}
