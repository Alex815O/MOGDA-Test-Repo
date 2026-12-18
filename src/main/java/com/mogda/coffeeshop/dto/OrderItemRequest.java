package com.mogda.coffeeshop.dto;

import com.mogda.coffeeshop.domain.Size;

public record OrderItemRequest(String menuItemId, int quantity, Size size) {

    public OrderItemRequest(String menuItemId, int quantity) {
        this(menuItemId, quantity, null);
    }
}
