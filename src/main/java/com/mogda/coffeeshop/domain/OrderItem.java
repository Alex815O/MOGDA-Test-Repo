package com.mogda.coffeeshop.domain;

import java.math.BigDecimal;

public class OrderItem {

    private final String menuItemId;
    private final String name;
    private final BigDecimal unitPrice;
    private final int quantity;

    public OrderItem(MenuItem item, int quantity) {
        this.menuItemId = item.getId();
        this.name = item.getName();
        this.unitPrice = item.getPrice();
        this.quantity = quantity;
    }

    public String getMenuItemId() {
        return menuItemId;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getLineTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
