package com.mogda.coffeeshop.service;

import com.mogda.coffeeshop.domain.OrderStatus;

public class OrderNotCancellableException extends RuntimeException {

    public OrderNotCancellableException(String orderId, OrderStatus status) {
        super("Order " + orderId + " can no longer be cancelled (status: " + status + ")");
    }
}
